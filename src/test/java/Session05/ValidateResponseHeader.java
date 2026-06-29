package Session05;

import org.testng.Assert;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import utilities.ConfigReader;

public class ValidateResponseHeader {

	
	//Old Code
//	@Test
//	public void GetSingleUser()
//	{
//	//Get Request Specification
//	RequestSpecification requestSpec = RestAssured.given().
//			header("x-api-key", "reqres_7110df15f4804710a5080ab0379eee00");;
//	
//	
//	//Specify base uri
//	requestSpec.baseUri("https://reqres.in");
//	requestSpec.basePath("/api/users/2");
//	
//	
//	//Create Get Request
//	Response response = requestSpec.get();
//	
//	//Validate response header
//	//for single attribute we use following header/getheader
//	String contentType = response.header("Content-Type");
//	
//	System.out.println("Value of Content Type "+contentType);
//	
//    String connection = response.header("connection");
//	
//	System.out.println("Value of connection  "+connection);
//	
//	//real all the response header attributes/keys and print their values
//	Headers headersList = response.getHeaders();
//	
//	//iterate over header list
//	for(Header header:headersList)
//	{
//		System.out.println(header.getName()+" : "+header.getValue());
//	}
//	
//	//validate header content-type, expected value : application/json;
//	
//	
//	}
	
	
	
	
	//New Non Bdd Code
	@Test
	public void GetSingleUser()
	{
	    // Create Request Specification
	    RequestSpecification requestSpec = RestAssured.given();

	    requestSpec.header("x-api-key",
	            ConfigReader.getProperty("apiKey"));

	    // Specify Base URI and Base Path
	    requestSpec.baseUri(
	            ConfigReader.getProperty("baseUrl"));

	    requestSpec.basePath("/api/users/2");

	    // Send GET Request
	    Response response = requestSpec.get();

	    // Print Response
	    System.out.println("Response Body:");
	    System.out.println(response.asPrettyString());

	    // Validate Status Code
	    Assert.assertEquals(response.getStatusCode(), 200);

	    // Read Single Header
	    String contentType = response.header("Content-Type");
	    System.out.println("Content-Type: " + contentType);

	    String connection = response.header("Connection");
	    System.out.println("Connection: " + connection);

	    // Read All Headers
	    Headers headersList = response.getHeaders();

	    System.out.println("===== Response Headers =====");

	    for (Header header : headersList)
	    {
	        System.out.println(
	                header.getName() + " : "
	                + header.getValue());
	    }

	    // Header Validation
	    Assert.assertTrue(
	            contentType.contains("application/json"),
	            "Content-Type is incorrect");
	}
	
	
	//BDD Format
	@Test
	public void GetSingleUser_BDD()
	{
	    given()
	        .header("x-api-key",
	                ConfigReader.getProperty("apiKey"))

	    .when()
	        .get(ConfigReader.getProperty("baseUrl")
	                + "/api/users/2")

	    .then()
	        .statusCode(200)
	        .header("Content-Type",
	                containsString("application/json"))
	        .log().headers();
	}
	
}
