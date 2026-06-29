package Session08;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Authorization {

	@Test
	public void BasicAutho() {

		// Get RequestSpecification Reference
		RequestSpecification requestSpec = RestAssured.given();

		// Specify base uri
		requestSpec.baseUri("http://postman-echo.com");
		requestSpec.basePath("/basic-auth");

		// perform get request
		// Response response = requestSpec.auth().basic("postman","password").get();

		// for preemptive
		Response response = requestSpec.auth().preemptive().basic("postman", "password").get();

		// print status line
		System.out.println("Response status: " + response.statusLine());

		// read response body
		String responseBodyString = response.getBody().asString();

		// print responseBody
		System.out.println("Resonse Body " + responseBodyString);
	}
	
	
	
	@Test
	public void DigestAutho() {

		// Get RequestSpecification Reference
		RequestSpecification requestSpec = RestAssured.given();

		// Specify base uri
		requestSpec.baseUri("https://httpbin.org");
		requestSpec.basePath("/digest-auth/undefined/Kunal/Kunal");

		// perform get request
		// Response response = requestSpec.auth().basic("postman","password").get();

		// for Digest Authrization
	//	Response response = requestSpec.get();
		Response response = requestSpec.auth().digest("Kunal", "Kunal").get();

		
		Assert.assertEquals(response.statusCode(), 200,"check for status code");
		// print status line
		System.out.println("Digest Authorization Response status: " + response.statusLine());

		// read response body
		String responseBodyString = response.getBody().asString();

		// print responseBody
		System.out.println("Digest Authorization Response Body " + responseBodyString);
	}

}
