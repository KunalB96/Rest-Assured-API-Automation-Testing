package Session03;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utilities.ConfigReader;
import static io.restassured.RestAssured.given;

public class Test_PutMethod {
	
	/*
	@Test
	public void test04() {
		
		JSONObject jsonData = new JSONObject();
		jsonData.put("name", "Sheetal");
		jsonData.put("job", "Teacher");
		
		RestAssured.baseURI="https://reqres.in/api/users/180";
		RestAssured.given().header("Content-type","application/json").
		header("x-api-key", "reqres_7110df15f4804710a5080ab0379eee00").
	//	contentType(ContentType.JSON).
		body(jsonData.toJSONString()).
		when().put().
		then().statusCode(200).log().all();
	}
       */
	
	
	//Non-BDD PUT Request
	@Test
	public void test04() {

	    JSONObject jsonData = new JSONObject();

	    jsonData.put("name", "Sheetal");
	    jsonData.put("job", "Teacher");

	    RequestSpecification request = RestAssured.given();

	    request.header("Content-Type", "application/json");
	    request.header("x-api-key", ConfigReader.getProperty("apiKey"));

	    request.body(jsonData.toJSONString());

	    Response response = request.put(
	            ConfigReader.getProperty("baseUrl") + "/api/users/429");

	    System.out.println("Status Code : " + response.getStatusCode());
	    System.out.println("Response Body : ");
	    System.out.println(response.asPrettyString());

	    Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	
	
	
	
	//With BDD format
	@Test
	public void test05() {

	    JSONObject jsonData = new JSONObject();

	    jsonData.put("name", "Sheetal");
	    jsonData.put("job", "Teacher");

	    RestAssured.baseURI = ConfigReader.getProperty("baseUrl");

	    given()

	        .header("x-api-key", ConfigReader.getProperty("apiKey"))
	        .header("Content-Type", "application/json")
	        .pathParam("userId", 429)
	        .body(jsonData.toJSONString())

	    .when()

	        .put("/api/users/{userId}")

	    .then()

	        .statusCode(200)
	        .log().all();
	}
	
}
