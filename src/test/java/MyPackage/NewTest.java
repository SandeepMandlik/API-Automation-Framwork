package MyPackage;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

public class NewTest {

	String url = "https://petstore.swagger.io/v2/user";
	String userName = "testUser";
	
	
	@Test(priority = 1)
	public void createUser() {
		System.out.println("=======first method started===========");
		HashMap hm = new HashMap();
		hm.clear();
		hm.put("id", 101);
		hm.put("username", "testUser");
		hm.put("firstName", "Sandeep");
		hm.put("lastName", "Mandlik");
		hm.put("email", "test@mail.com");
		hm.put("password", "12345");
		hm.put("phone", "9876543210");
		hm.put("userStatus", "1");

		given()
		      .header("Content-Type", "application/json")
		      .body(hm)
	    .when()
	          .post(url)
	    .then()
	          .statusCode(200)
	          .header("Content-Type", "application/json")
	          .header("access-control-allow-origin", "*")
	          .header("access-control-allow-methods", "GET, POST, DELETE, PUT")
	          .header("access-control-allow-headers", "Content-Type, api_key, Authorization")
	          .header("server", "Jetty(9.2.9.v20150224)")
	          .log().all();
	}

	
	@Test(priority = 2, dependsOnMethods = {"createUser"})
	public void getUser() {
		System.out.println("=======second method started===========");
	     given()
		      .header("Content-Type", "application/json")
		.when()
		     .get(url + "/" + userName)
		.then()
		     .statusCode(200)
		     .log().all()
	         .body("email", equalTo("test@mail.com"))
	         .body("password", equalTo("12345"))
	         .body("userStatus", equalTo(1));
	}
	
	@Test(priority = 3)
	public void updateUser() {
		System.out.println("=======Third method started===========");
		HashMap map = new HashMap();
		map.clear();
		map.put("id", 101);
		map.put("username", "testUser");
		map.put("firstName", "Sandeep Updated");
		map.put("lastName", "Mandlik Updated");
		map.put("email", "test@mail.com");
		map.put("password", "12345");
		map.put("phone", "9876543210");
		map.put("userStatus", "1");

		given()
		      .header("Content-Type", "application/json")
		      .body(map)
	    .when()
	          .put(url + "/" + userName)
	    .then()
	          .statusCode(200)
	          .log().all();
	}

	
	@Test(priority = 4)
	public void deleteUser() {
		System.out.println("=======fourth method started===========");
		given()
		      .header("Content-Type", "application/json")
		.when()
		     .delete(url + "/" + userName)
		.then()
		     .statusCode(200);
	}
	
	
}
