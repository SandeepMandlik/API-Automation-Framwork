package API_TestCase;

import org.testng.annotations.Test;
import com.github.javafaker.Faker;
import API_Payload.createUserPayload;
import API_Request.userRequest;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import java.io.File;
import java.util.concurrent.TimeUnit;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.module.jsv.JsonSchemaValidator.*;

public class UserModuleTestCases {
	
	createUserPayload obj_createUserPayload = new createUserPayload();
	Faker fakerData;
	String emailId="";
	
	
	//===================================Create User Call Validation==================================
	@Test(priority=1)
	public void test_userCreation() {
		
		Response response = userRequest.createUser(obj_createUserPayload);
		response.then().log().all();
		
		//Status code validation
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertEquals(response.getStatusLine(),"HTTP/1.1 200 OK");       
 
		//Header Validation
		Assert.assertEquals(response.header("Content-Type"), "application/json");
		Assert.assertEquals(response.header("access-control-allow-origin"), "*");
		Assert.assertEquals(response.header("access-control-allow-methods"), "GET, POST, DELETE, PUT");
		Assert.assertEquals(response.header("access-control-allow-headers"), "Content-Type, api_key, Authorization");
		Assert.assertEquals(response.header("server"), "Jetty(9.2.9.v20150224)");
		Assert.assertNotNull(response.getHeader("Date"));
		
		//Response Time Validation
        long responseTime = response.getTimeIn(TimeUnit.MILLISECONDS);
        Assert.assertTrue(responseTime < 3000);
        
        //Response Body Validation
        Assert.assertEquals(response.body().jsonPath().getInt("code"), 200);
        Assert.assertEquals(response.body().jsonPath().getString("type"), "unknown"); 
        
	}
	
	//===================================Get User Call Validation==================================
	@Test(priority=2)
	public void test_getUser() {
	
		Response response = userRequest.getUser(obj_createUserPayload.getUsername());
		Assert.assertEquals(response.statusCode(), 200);
		System.out.println("======original data====");
		response.then().log().all();
	}	

	@Test(priority=3)
	public void test_getUser_SchemaValidation() {
	
		Response response = userRequest.getUser(obj_createUserPayload.getUsername());

		String filePath = "C:\\Users\\lenovo\\eclipse-workspace\\Batch5\\TestSchema.json";
		File file = new File(filePath);
		
		response.then().body(matchesJsonSchema(file));
	}

	//===================================Update User Call Validation==================================
	@Test(priority=4)
	public void test_updateUser() {
		
		//obj_createUserPayload.setEmail(fakerData.internet().emailAddress());
		
		
		obj_createUserPayload.setEmail(obj_createUserPayload.getEmail()+" Updated");
		
		emailId = obj_createUserPayload.getEmail();
		
		Response response = userRequest.updateUser(obj_createUserPayload.getUsername(), obj_createUserPayload);
		response.then().log().all();
		
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertEquals(response.getStatusLine(),"HTTP/1.1 200 OK");
        long responseTime = response.getTimeIn(TimeUnit.MILLISECONDS);
        Assert.assertTrue(responseTime < 3000);
        

	}
	
	@Test(priority=5)
	public void test_updateUser_ResponseTimeValidation() {
		
		Response response = userRequest.updateUser(obj_createUserPayload.getUsername(), obj_createUserPayload);

        long responseTime = response.getTimeIn(TimeUnit.MILLISECONDS);
        Assert.assertTrue(responseTime < 3000);
        Assert.assertEquals(response.body().jsonPath().getInt("code"), 200);
        Assert.assertEquals(response.body().jsonPath().getString("type"), "unknown");
	}
	
	@Test(priority=6)
	public void test_getUpdatedUser() {
	
		Response response = userRequest.getUser(obj_createUserPayload.getUsername());
		System.out.println("======Updated email data====");
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertEquals(response.body().jsonPath().getString("email"), emailId);
	}
	
	//===================================Delete User Call Validation==================================
	@Test(priority=7)
	public void test_deleteUser() {
		
		Response response = userRequest.deleteUser(obj_createUserPayload.getUsername());
		response.then().log().all();
		
		Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.body().jsonPath().getInt("code"), 200);
        Assert.assertEquals(response.body().jsonPath().getString("type"), "unknown"); 
        Assert.assertEquals(response.body().jsonPath().getString("message"), obj_createUserPayload.getUsername()); 
	}
	
	@BeforeClass
	public void initTestCase() {
		
		fakerData = new Faker();
		
		obj_createUserPayload.setId(fakerData.hashCode());
		obj_createUserPayload.setUsername(fakerData.name().username());
		obj_createUserPayload.setFirstName(fakerData.name().firstName());
		obj_createUserPayload.setLastName(fakerData.name().lastName());
		obj_createUserPayload.setEmail(fakerData.internet().emailAddress());
		obj_createUserPayload.setPassword(fakerData.internet().password(6, 10));
		obj_createUserPayload.setPhone(fakerData.phoneNumber().cellPhone());
		obj_createUserPayload.setUserStatus(fakerData.hashCode());
	}

	@AfterClass
	public void cleanUpTestCase() {

		Response response = userRequest.deleteUser(obj_createUserPayload.getUsername());
		
		Assert.assertEquals(response.getStatusCode(), 404);

	}

}
