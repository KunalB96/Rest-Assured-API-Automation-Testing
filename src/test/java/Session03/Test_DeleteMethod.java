package Session03;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utilities.ConfigReader;
import static io.restassured.RestAssured.given;

public class Test_DeleteMethod {
	
	/*
	//old code
	@Test
	public void test06() {
	    RestAssured.baseURI = "https://reqres.in/api/users/180";

	    RestAssured
	        .given()
	        .header("x-api-key", "")
	        .when()
	        .delete("/api/users/429")
	        .then()
	        .log().all()
	        .statusCode(204);
	}
	   */
	
	
	//Non BDD Format
	@Test
	public void test06() {

	    RequestSpecification request = RestAssured.given();

	    request.header("x-api-key",
	            ConfigReader.getProperty("apiKey"));

	    request.pathParam("userId", 429);

	    Response response = request.delete(
	            ConfigReader.getProperty("baseUrl")
	            + "/api/users/{userId}");

	    System.out.println("Status Code: "
	            + response.getStatusCode());

	    Assert.assertEquals(response.getStatusCode(), 204);
	}
	
	
	//BDD Format
	@Test
	public void test07() {

	    RestAssured.baseURI = ConfigReader.getProperty("baseUrl");

	    given()

	        .header("x-api-key",
	                ConfigReader.getProperty("apiKey"))
	        .pathParam("userId", 429)

	    .when()

	        .delete("/api/users/{userId}")

	    .then()

	        .statusCode(204)
	        .log().all();
	}
	


}
