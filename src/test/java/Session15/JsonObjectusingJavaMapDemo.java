package Session15;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utilities.ConfigReader;


public class JsonObjectusingJavaMapDemo {

	
	@Test(enabled=true)
	public void createAuthToken()
	{
		/*{
		 "username": "admin",
		 "password": "password123"
		} */
		
		Map<String,String> authToken = new HashMap<String,String>();
		authToken.put("username", "admin");
		authToken.put("password", "password123");
		
		
    	Response response=	RestAssured.given()
		.baseUri("https://restful-booker.herokuapp.com/auth")
		.contentType(ContentType.JSON)
		.body(authToken)
		.post();
    	
    	response.prettyPrint();
		
    	//verify status code
    	Assert.assertEquals(response.statusCode(),200, "check for status code");
	}
	
	
	@Test(enabled=true)
	public void creatuser()
	{
		/*
		 * "firstName":"Amod",
		 * "lastName":"Roy",
		 * "age":"28,
		 * "salary":10000.56,
		 * "IsMarried":true,
		 * "Hobbies":{"Music","Computer","Games"],
		 * "TechSkill":{
		 *      "Programming language":"Java",
		 *      "WebAutomation":"Selenium",
		 *      "API testing": "Rest Assured"
		 * 
		 * }
		 */
		
		HashMap<String,Object> UserData = new HashMap<String,Object>();
		UserData.put("firstName", "Amod");
		UserData.put("lastName", "Roy");
		UserData.put("age", 28);
		UserData.put("salary", 10000.56);
		UserData.put("IsMarried", true);
		
		ArrayList<String> hobbies = new ArrayList<String>();
		hobbies.add("Music");
		hobbies.add("Computer");
		hobbies.add("Games");
		UserData.put("Hobbies",hobbies);
		
		HashMap<String,String> TechSkill = new HashMap<String,String>();
		TechSkill.put("Programming language", "Java");
		TechSkill.put("WebAutomation", "Selenium");
		TechSkill.put("API testing", "Rest Assured");
		UserData.put("TechSkill",TechSkill);
		
		ConfigReader configReader = new ConfigReader();

		String apiKey = configReader.getProperty("apiKey");
		String baseUrl = configReader.getProperty("baseUrl");

		System.out.println("API Key: " + apiKey);
		System.out.println("Base URL: " + baseUrl);

		Assert.assertNotNull(apiKey, "API key is missing");
		
		Response response=	RestAssured.given()
			//	.baseUri("https://reqres.in/api/users")
				 .baseUri(baseUrl)
				 .header("x-api-key", apiKey)
				.contentType(ContentType.JSON)
				.body(UserData)
				.post("/api/users");
		    	
		    	response.prettyPrint();
				
		    	//verify status code
		    	Assert.assertEquals(response.statusCode(),201, "check for status code");
		
	}
}
