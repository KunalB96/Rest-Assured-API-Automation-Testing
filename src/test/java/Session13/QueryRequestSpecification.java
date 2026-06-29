package Session13;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.QueryableRequestSpecification;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.SpecificationQuerier;

public class QueryRequestSpecification {

	
	@Test
	public void createUser() {
		// create json data
		JSONObject jsonData = new JSONObject();
		jsonData.put("name", "Shruti");
		jsonData.put("job", "QA");

		// Get RequestSpecification Reference
		RequestSpecification requestSpec = RestAssured.given();

		// Specify base uri
		requestSpec.baseUri("https://reqres.in/");
		requestSpec.basePath("api/users").
		contentType(ContentType.JSON)
		.body(jsonData.toJSONString()).header("header1", "header1value");
			
		
		//query details from request specification 
		QueryableRequestSpecification queryRequest = SpecificationQuerier.query(requestSpec);
		
		
		//get base URI & Path
		String retrieveBaseURI = queryRequest.getBaseUri();
		System.out.println("Base URI: "+retrieveBaseURI );
		
		String retrieveBasePath = queryRequest.getBasePath();
		System.out.println("Base Path: "+retrieveBasePath );
		
		// get request body
		String retrieveBody = queryRequest.getBody();
		System.out.println("Body: "+retrieveBody);
		
		
		//get request headers
		Headers allHeaders= queryRequest.getHeaders();
		System.out.println("\n--------------Request Headers----------------");
		
		for(Header h:allHeaders)
		{
			System.out.println("Header name:"+h.getName()+"\tHeader value:"+h.getValue());
		}

	}

}
