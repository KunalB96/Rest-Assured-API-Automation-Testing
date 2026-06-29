package FirstGetRequest;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.testng.Assert;
import io.restassured.specification.RequestSpecification;
import utilities.ConfigReader;

//public class FirstGetRequest {
//
//	//https://reqres.in/api/users/2
//	
//	@Test
//	void testCase01() {
//    Response res = RestAssured.get("https://reqres.in/api/users/2");
//    System.out.println(res.asString());
//    System.out.println("Status Code: "+res.getStatusCode());
//
//	}
//}

public class FirstGetRequest {

	@Test
	public void testCase01() {

		RequestSpecification request = RestAssured.given();

		request.header("x-api-key", ConfigReader.getProperty("apiKey"));

		// Response res = request.get("https://reqres.in/api/users/2");

		/*
		 * //Using Path Parameters request.queryParam("page", 2);
		 * 
		 * Response res = request.get( ConfigReader.getProperty("baseUrl") +
		 * "/api/users");
		 * 
		 * 
		 * // Using Query Parameters request.queryParam("page", 2);
		 * 
		 * Response res = request.get( ConfigReader.getProperty("baseUrl") +
		 * "/api/users");
		 * 
		 */

		// another simple method
		Response res = request.get(ConfigReader.getProperty("baseUrl") + "/api/users/2");

		System.out.println(res.asPrettyString());
		System.out.println("Status Code: " + res.getStatusCode());

		Assert.assertEquals(res.getStatusCode(), 200);
	}

// With BDD Style
	@Test
	void testCase02() {

		Response res = RestAssured.given().header("x-api-key", ConfigReader.getProperty("apiKey")).when()
				// .get("https://reqres.in/api/users/2");
				.get(ConfigReader.getProperty("baseUrl") + "/api/users/2");

		System.out.println(res.asPrettyString());
		System.out.println("Status Code: " + res.getStatusCode());
	}

}
