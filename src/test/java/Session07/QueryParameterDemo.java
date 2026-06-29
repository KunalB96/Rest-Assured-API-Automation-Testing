package Session07;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utilities.ConfigReader;

public class QueryParameterDemo {

	
	//Old Code
//	@Test
//	public void filterData() {
//		// Get RequestSpecification Reference
//		RequestSpecification requestSpec = RestAssured.given();
//
//		// Specify base uri
//		requestSpec.baseUri("https://reqres.in");
//		requestSpec.basePath("/api/users");
//		requestSpec.queryParam("page", 2).queryParam("id", 10);
//		
//		//perform get request
//		Response response = requestSpec.get();
//		
//		//read response body
//		String responseBodyString = response.getBody().asString();
//		
//		//print responseBody
//		System.out.println("Resonse Body "+responseBodyString);
//		
//		//get json path view of response body
//		JsonPath jsonPathView = response.jsonPath();
//		
//		//get first name
//		String firstName = jsonPathView.get("data.first_name");
//		
//		Assert.assertEquals(firstName,"Byron","verify first name");
//		
//
//	}
	
	
	//New Code
	@Test
	public void filterData()
	{
	    RequestSpecification requestSpec =
	            RestAssured.given();

	    requestSpec.header(
	            "x-api-key",
	            ConfigReader.getProperty("apiKey"));

	    requestSpec.baseUri(
	            ConfigReader.getProperty("baseUrl"));

	    requestSpec.basePath("/api/users");

	    requestSpec.queryParam("page", 2);
	    requestSpec.queryParam("id", 10);

	    Response response = requestSpec.get();

	    System.out.println("Response Body:");
	    System.out.println(response.asPrettyString());

	    Assert.assertEquals(
	            response.getStatusCode(),
	            200);

	    JsonPath jsonPathView =
	            response.jsonPath();

	    String firstName =
	            jsonPathView.getString(
	                    "data.first_name");

	    System.out.println(
	            "First Name = " + firstName);

	    Assert.assertEquals(
	            firstName,
	            "Byron",
	            "Verify first name");
	}
	
}
