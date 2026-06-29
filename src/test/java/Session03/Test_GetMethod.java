package Session03;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utilities.ConfigReader;

public class Test_GetMethod {

	@Test
	public void Test01() {

		RequestSpecification request = RestAssured.given();

		request.header("x-api-key", ConfigReader.getProperty("apiKey"));

		Response response = request.get(ConfigReader.getProperty("baseUrl") + "/api/users/2");

		System.out.println("Response Code: " + response.getStatusCode());
		System.out.println("Response Body: " + response.getBody().asString());
		System.out.println("Response Time: " + response.getTime());
		System.out.println("Response Header: " + response.getHeader("Content-Type"));

		// Assert.assertEquals(response.getStatusCode(), 200);

		// Validate Status Code
		int expectedStatusCode = 200;
		int ActualStatusCode = response.getStatusCode();

		Assert.assertEquals(expectedStatusCode, ActualStatusCode);

	}

	// API Testing With BDD Framework Get Request

	@Test
	public void Test02() {
		baseURI = ConfigReader.getProperty("baseUrl");

		given().header("x-api-key", ConfigReader.getProperty("apiKey")).pathParam("userId", 2) // -------for path
																								// parameter
				// .queryParam("page", 2) //-------for query parameter

				.when().get("/api/users/{userId}") // -------for path parameter
				// .get("/api/users") //-------for query parameter

				.then().log().all().statusCode(200);
	}

}
