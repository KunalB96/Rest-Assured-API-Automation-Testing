package Session06;


import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;
import utilities.ConfigReader;

public class ValidateJSONResponseBody {
	
	
    //old Code
//	@Test
//	public void UserListResponseBody()
//	{
//		
//		//Get RequestSpecification Reference
//		RequestSpecification requestSpec = RestAssured.given();
//		
//		
//		//Specify base uri
//		requestSpec.baseUri("https://reqres.in");
//		requestSpec.basePath("/api/users?page=2");
//		
//		//create / perform get request
//		Response response = requestSpec.get();
//		
//		//read response body
//		ResponseBody responseBody = response.getBody();
//		
//	   
//		String responseString = responseBody.asString();
//		
//		//print response body
//		System.out.println("Response Body :"+ responseString);
//		
//		//check for presence of "Janet" in response body
//		
//	//	Assert.assertEquals(responseString.contains("Janet"),true,"check for presence of Janet");
//	
//		
//		
//		//get json path view of response body
//		JsonPath jsonPathView = responseBody.jsonPath();
//		
//		//x.data[4].first_name
//		String firstName = jsonPathView.get("data[1].first_name");
//		
//		System.out.println("emial address: "+jsonPathView.get("data[1].avatar"));
//		
//		Assert.assertEquals(firstName,"Janet","check for first name as Janet");
//		
//	
//	}
	
	
	
	//New Code
	@Test
	public void UserListResponseBody()
	{
	    // Create Request Specification
	    RequestSpecification requestSpec = RestAssured.given();

	    // Add API Key
	    requestSpec.header("x-api-key",
	            ConfigReader.getProperty("apiKey"));

	    // Base URI
//	    requestSpec.baseUri(
//	            ConfigReader.getProperty("baseUrl"));
//
//	    // Endpoint
//	    requestSpec.basePath("/api/users");
//
//	    // Query Parameter
//	    requestSpec.queryParam("page", 2);
	    
	    Response response = requestSpec.get(
	            ConfigReader.getProperty("baseUrl")
	            + "/api/users?page=2");

	    // Send GET Request
	//    Response response = requestSpec.get();

	    // Validate Status Code
	    Assert.assertEquals(response.getStatusCode(), 200);

	    // Read Response Body
	    ResponseBody responseBody = response.getBody();

	    String responseString = responseBody.asString();

	    System.out.println("Response Body:");
	    System.out.println(responseString);

	    // Check if Lindsay exists in response
	    Assert.assertTrue(
	            responseString.contains("Lindsay"),
	            "Lindsay is not present in response");

	    // Convert Response to JsonPath
	    JsonPath jsonPathView = responseBody.jsonPath();

	    // Read specific values
	    String firstName =
	            jsonPathView.getString("data[1].first_name");

	    String email =
	            jsonPathView.getString("data[1].email");

	    String avatar =
	            jsonPathView.getString("data[1].avatar");

	    System.out.println("First Name: " + firstName);
	    System.out.println("Email: " + email);
	    System.out.println("Avatar: " + avatar);

	    // Validation
	    Assert.assertEquals(
	            firstName,
	            "Lindsay",
	            "First name is incorrect");
	}
}
