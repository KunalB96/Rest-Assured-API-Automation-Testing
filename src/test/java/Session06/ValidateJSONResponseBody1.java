package Session06;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class ValidateJSONResponseBody1 {
	
	

	@Test
	public void UserListResponseBody()
	{
		
		//Get RequestSpecification Reference
		RequestSpecification requestSpec = RestAssured.given();
		
		
		//Specify base uri
		requestSpec.baseUri("https://api.restful-api.dev");
		requestSpec.basePath("/objects");
		
		//create / perform get request
		Response response = requestSpec.get();
		
		//read response body
		ResponseBody responseBody = response.getBody();
		
	   
		String responseString = responseBody.asString();
		
		//print response body
		System.out.println("Response Body :"+ responseString);
		
		//check for presence of "Janet" in response body
		
	//	Assert.assertEquals(responseString.contains("Janet"),true,"check for presence of Janet");
	
		
		
		//get json path view of response body
		JsonPath jsonPathView = responseBody.jsonPath();
		
		//x.data[4].first_name
		String firstName = jsonPathView.get("data[1].first_name");
		
		System.out.println("emial address: "+jsonPathView.get("data[1].avatar"));
		
		Assert.assertEquals(firstName,"Janet","check for first name as Janet");
		
	
	}
	

}
