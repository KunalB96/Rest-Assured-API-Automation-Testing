package Session16;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utilities.ConfigReader;

public class JSONArrayDemo {

	
	@Test(enabled=true)
	public void createUserUsingJSONArray()
	{
		
		//create JSONObject for users
		JSONObject user1 = new JSONObject();
		user1.put("firstName", "Kunal");
		user1.put("lastName", "Malhotra");
		user1.put("age", 28);
		user1.put("salary", 10000.56);
		
		JSONObject user2 = new JSONObject();
		user2.put("firstName", "Prachi");
		user2.put("lastName", "Roy");
		user2.put("age", 28);
		user2.put("salary", 10000.59);
		
		JSONObject user3 = new JSONObject();
		user3.put("firstName", "Priyanka");
		user3.put("lastName", "Roy");
		user3.put("age", 28);
		user3.put("salary", 10000.58);
		
		//add JSON Object o JSONArray
		JSONArray UsersPayLoad = new JSONArray();
		UsersPayLoad.add(user1);
		UsersPayLoad.add(user2);
		UsersPayLoad.add(user3);
		
		//Read  API key from Config.properties file
		ConfigReader configReader = new ConfigReader();

		String apiKey = configReader.getProperty("apiKey");
		String baseUrl = configReader.getProperty("baseUrl");

	//	System.out.println("API Key: " + apiKey);
		System.out.println("Base URL: " + baseUrl);

	    Assert.assertNotNull(apiKey, "API key is missing");
		
		
		//create request specification
	//	RequestSpecification requestSpec = RestAssured.given();
		
		// Specify base url
	//	requestSpec.baseUri("https://reqres.in/api/users");
	//	requestSpec.contentType(ContentType.JSON);
	//	requestSpec.body(UsersPayLoad);
		
		
		
		//perform psot request
	//	Response response = requestSpec.post();
		
	    Response response = RestAssured.given()
	            .baseUri(baseUrl)
	            .basePath("/api/users")
	            .header("x-api-key", apiKey)
	            .contentType(ContentType.JSON)
	            .body(UsersPayLoad.toJSONString())
	            .log().all()
	            .post();
		
		response.prettyPrint();
    	//verify status code
    	Assert.assertEquals(response.statusCode(),201, "check for status code");
		
		
		
	}
	
	
	@Test
	public void createUserUsingJSONList()
	{
		
		//create JSONObject for users
		Map<String,Object> user1 = new HashMap<String,Object>();
		user1.put("firstName", "Kunal");
		user1.put("lastName", "Malhotra");
		user1.put("age", 28);
		user1.put("salary", 10000.56);
		
		Map<String,Object> user2 = new HashMap<String,Object>();
		user2.put("firstName", "Prachi");
		user2.put("lastName", "Roy");
		user2.put("age", 28);
		user2.put("salary", 10000.59);
		
		Map<String,Object> user3 = new HashMap<String,Object>();
		user3.put("firstName", "Priyanka");
		user3.put("lastName", "Roy");
		user3.put("age", 28);
		user3.put("salary", 10000.58);
		
		//create JSON Array using List
		List<Map<String,Object>> jsonArrayListPayLoad = new ArrayList<>();
		jsonArrayListPayLoad.add(user1);
		jsonArrayListPayLoad.add(user2);
		jsonArrayListPayLoad.add(user3);
		
		
		//Read  API key from Config.properties file
				ConfigReader configReader = new ConfigReader();

				String apiKey = configReader.getProperty("apiKey");
				String baseUrl = configReader.getProperty("baseUrl");

		//		System.out.println("API Key: " + apiKey);
				System.out.println("Base URL: " + baseUrl);

				Assert.assertNotNull(apiKey, "API key is missing");
		
		
		//create request specification
	//	RequestSpecification requestSpec = RestAssured.given();
		
		// Specify base url
//		requestSpec.baseUri("https://reqres.in/api/users");
//		requestSpec.contentType(ContentType.JSON);
	//	requestSpec.body(jsonArrayListPayLoad);
		
		//perform psot request
	//	Response response = requestSpec.post();
		
				 Response response = RestAssured.given()
				            .baseUri(baseUrl)
				            .basePath("/api/users")
				            .header("x-api-key", apiKey)
				            .contentType(ContentType.JSON)
				            .body(jsonArrayListPayLoad)
				            .log().all()
				            .post();
		
		
		response.prettyPrint();
    	//verify status code
    	Assert.assertEquals(response.statusCode(),201, "check for status code");
		
		
		
	}
}
