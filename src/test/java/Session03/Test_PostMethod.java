package Session03;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utilities.ConfigReader;

public class Test_PostMethod {

	// Non BDD format
	@Test
	public void test03() {

		JSONObject jsonData = new JSONObject();

		jsonData.put("name", "Prachi");
		jsonData.put("job", "QA");

		RequestSpecification request = RestAssured.given();

		request.header("Content-Type", "application/json");
		request.header("x-api-key", ConfigReader.getProperty("apiKey"));

		request.body(jsonData.toJSONString());

		Response response = request.post(ConfigReader.getProperty("baseUrl") + "/api/users");

		System.out.println("Status Code : " + response.getStatusCode());
		System.out.println("Response Body : " + response.asPrettyString());

	}

	// New BDD code

	@Test
	public void test04() {

		JSONObject jsonData = new JSONObject();

		jsonData.put("name", "Prachi");
		jsonData.put("job", "QA");

		RestAssured.baseURI = ConfigReader.getProperty("baseUrl");

		RestAssured.given()

				.header("Content-Type", "application/json").header("x-api-key", ConfigReader.getProperty("apiKey"))

				.body(jsonData.toJSONString())

				.when()

				.post("/api/users")

				.then()

				.statusCode(201).log().all();
	}

}
