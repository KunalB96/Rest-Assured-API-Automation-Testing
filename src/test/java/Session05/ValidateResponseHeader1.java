package Session05;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ValidateResponseHeader1 {
	
	@Test
	public void GetSingleUser()
	{
	//Get Request Specification
	RequestSpecification requestSpec = RestAssured.given();
	
	//Specify base uri
	requestSpec.baseUri("https://api.restful-api.dev");
	requestSpec.basePath("/objects/7");
	
	
	//Create Get Request
	Response response = requestSpec.get();
	
	// ===== PRINT RESPONSE BODY =====
    String responseBody = response.getBody().asString();
    System.out.println("Response Body:");
    System.out.println(responseBody);
	
	//Validate response header
	//for single attribute we use following header/getheader
	String contentType = response.header("Content-Type");
	
	System.out.println("Value of Content Type "+contentType);
	
    String connection = response.header("connection");
	
	System.out.println("Value of connection  "+connection);
	
	//real all the response header attributes/keys and print their values
	Headers headersList = response.getHeaders();
	
	//iterate over header list
	for(Header header:headersList)
	{
		System.out.println(header.getName()+" : "+header.getValue());
	}
	
	//validate header content-type, expected value : application/json;
	Assert.assertEquals(contentType,"application/json;charset=UTF-8","Header Content Type is mismatch");
	
	}
	

}
