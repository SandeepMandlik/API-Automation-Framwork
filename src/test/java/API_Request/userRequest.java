package API_Request;

import static io.restassured.RestAssured.*;

import API_EndPoint.URL_Factory;
import API_Payload.createUserPayload;
import io.restassured.response.Response;

public class userRequest {

	//Post
	public static Response createUser(createUserPayload payload) {
	Response response =	given()
		     .header("accept","application/json")
		     .header("Content-Type","application/json")
		     .body(payload)
		     
		.when()
		      .post(URL_Factory.createUser);
		
	return response;
	
	}
	
	//Get
	public static Response getUser(String userName) {
		Response response =	given()
			     .header("accept","application/json")
			     .pathParam("username", userName)
			     
			.when()
			      .get(URL_Factory.getUser);
		
		return response;
	}
	
	//Update
	public static Response updateUser(String userName, createUserPayload payload) {
		Response response =	given()
			     .header("accept","application/json")
			     .header("Content-Type","application/json")
			     .pathParam("username", userName)
			     .body(payload)
			     
			.when()
			      .put(URL_Factory.updateUser);
			
		return response;
	}
	
	//Delete
	public static Response deleteUser(String userName) {
		Response response =	given()
			     .header("accept","application/json")
			     .pathParam("username", userName)
			     
			.when()
			      .delete(URL_Factory.deleteUser);
		
		return response;
	}
}
