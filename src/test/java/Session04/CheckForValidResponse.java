package Session04;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import utilities.ConfigReader;


public class CheckForValidResponse {

//	Old Code
//	@Test(enabled=false)
//	public void getSingleUser()
//	{
//		//specify baseuri
//	//	RestAssured.baseURI="https://reqres.in/api/users/2";
//		baseURI="https://reqres.in/api/users/2";
//		//get Request specification of the request
//	//	RequestSpecification requestSpec = RestAssured.given().
//		RequestSpecification requestSpec = given().
//				header("x-api-key", "reqres_7110df15f4804710a5080ab0379eee00");
//		
//		//call get method
//		Response response = requestSpec.get();
//		
//		//get response code
//		int statusCode = response.getStatusCode();
//		
//		 //  PRINT JSON RESPONSE HERE
//	    System.out.println("Response Body:");
//	    System.out.println(response.asPrettyString());
//		
//		//validate actualstatuscode with expected;
//	//	Assert.assertEquals(statusCode/*Actual status code*/, 200/*Expected status code*/,"Inorrect status code received");
//        
//		String statusLine = response.getStatusLine();
//		
//		Assert.assertEquals(statusLine, "HTTP/1.1 200 OK","Inorrect status line received");
//	
//	
//	}
	
	
	@Test(enabled=true)
	public void getSingleUser()
	{
	    RestAssured.baseURI = ConfigReader.getProperty("baseUrl");

	    RequestSpecification requestSpec = RestAssured.given();

	    requestSpec.header("x-api-key",
	            ConfigReader.getProperty("apiKey"));

	    Response response = requestSpec.get("/api/users/2");

	    int statusCode = response.getStatusCode();

	    System.out.println("Status Code: " + statusCode);

	    System.out.println("Response Body:");
	    System.out.println(response.asPrettyString());

	    String statusLine = response.getStatusLine();

	    Assert.assertEquals(statusCode, 200,
	            "Incorrect status code received");

	    Assert.assertEquals(statusLine,
	            "HTTP/1.1 200 OK",
	            "Incorrect status line received");
	}
	

	
	//Old Code
//	@Test(enabled=false)
//	public void getSingleUserValidatableResponse()
//	{
//		//specify baseuri
//	//	RestAssured.baseURI="https://reqres.in/api/users/2";
//		baseURI="https://reqres.in/api/users/2";
//		
//		//get Request specification of the request
//	//	RequestSpecification requestSpec = RestAssured.given().
//		RequestSpecification requestSpec = given().
//				header("x-api-key", "api_key"); 
//		
//		//call get method
//		Response response = requestSpec.get();
//		
//		 //  PRINT JSON RESPONSE HERE
//	    System.out.println("Response Body:");
//	    System.out.println(response.asPrettyString());
//
//		
//		ValidatableResponse  validateRes =response.then();
//		
//		//status code
//		validateRes.statusCode(200);
//		
//		//status line
//		validateRes.statusLine("HTTP/1.1 200 OK");
//	}
	
	
	//Non BDD
	@Test(enabled=true)
	public void getSingleUserValidatableResponse()
	{
	    RestAssured.baseURI = ConfigReader.getProperty("baseUrl");

	    RequestSpecification requestSpec = RestAssured.given();

	    requestSpec.header("x-api-key",
	            ConfigReader.getProperty("apiKey"));

	    Response response = requestSpec.get("/api/users/2");

	    System.out.println("Response Body:");
	    System.out.println(response.asPrettyString());

	    // Status Code Validation
	    Assert.assertEquals(response.getStatusCode(),
	            200,
	            "Incorrect status code received");

	    // Status Line Validation
	    Assert.assertEquals(response.getStatusLine(),
	            "HTTP/1.1 200 OK",
	            "Incorrect status line received");
	}
	
	
	//with hybrid BDD
	@Test(enabled=false)
	public void getSingleUserValidatableResponse1()
	{
	    RestAssured.baseURI = ConfigReader.getProperty("baseUrl");

	    RequestSpecification requestSpec = RestAssured.given();

	    requestSpec.header("x-api-key",
	            ConfigReader.getProperty("apiKey"));

	    Response response = requestSpec.get("/api/users/2");

	    System.out.println("Response Body:");
	    System.out.println(response.asPrettyString());

	    ValidatableResponse validateRes = response.then();

	    validateRes.statusCode(200);

	    validateRes.statusLine("HTTP/1.1 200 OK");
	}
	
	
	//BDD Format
	//Old Code
//	@Test(enabled=true)
//	public void getSingleUser_BDDStyle()
//	{
//		
//		given().header("x-api-key", "api_key")
//		
//		.when()
//		  .get("https://reqres.in/api/users/2") 
//		
//		.then().log().all() 
//		.statusCode(200).
//		statusLine("HTTP/1.1 200 OK");
//	
//	}
	
	
	//New Code
	

	@Test
	public void getSingleUser_BDDStyle()
	{
	    given()

	        .header("x-api-key",
	                ConfigReader.getProperty("apiKey"))

	    .when()

	        .get(ConfigReader.getProperty("baseUrl")
	                + "/api/users/2")

	    .then()

	        .log().all()
	        .statusCode(200)
	        .statusLine("HTTP/1.1 200 OK");
	}
	
}
