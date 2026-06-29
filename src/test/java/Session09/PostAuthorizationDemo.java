package Session09;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class PostAuthorizationDemo {

	@Test
	public void BearerToken()
	{
		
		// Get RequestSpecification Reference
		RequestSpecification requestSpec = RestAssured.given();

		// Specify base uri
		requestSpec.baseUri("https://gorest.co.in");
		requestSpec.basePath("public/v2/users");
		
		JSONObject payload = new JSONObject();
		payload.put("name", "Hritik");
		payload.put("gender", "Male");
		payload.put("email", "Hritik456@gmail.com");
		payload.put("status", "Active");
		
		String AuthToken = "Bearer 554347fea113f94460a8126933dd1728d172466c5b722e50a8204d2474c96187";
		
		requestSpec.headers("Authorization", AuthToken).
		contentType(ContentType.JSON).
		body(payload.toJSONString());
		
		//perform post request
		Response response = requestSpec.post();
		
		Assert.assertEquals(response.statusCode()/*actual*/, 201/*expected*/,"check for status code");

		//print status line
		System.out.println(" Response status line: " + response.statusLine());

		System.out.println("Response Body " + response.body().asString());

	}
}
