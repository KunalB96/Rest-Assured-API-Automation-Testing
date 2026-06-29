package Session10;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AuthorizationDemo {
	
	//https://api.openweathermap.org/data/2.5/weather?q={city name}&appid={API key}
	
	@Test
	public void GetWeatherDataByCity()
	{
		// Get RequestSpecification Reference
		RequestSpecification requestSpec = RestAssured.given();
		
		// Specify base uri
		requestSpec.baseUri("https://api.openweathermap.org");
		requestSpec.basePath("/data/2.5/weather");
		requestSpec.queryParam("q", "Pune").queryParam("appid", "");
		Response response = requestSpec.get();
		
		Assert.assertEquals(response.statusCode()/*actual*/, 200/*expected*/,"check for status code");

		//print status line
		System.out.println(" Response status line: " + response.statusLine());

		System.out.println("Response Body " + response.body().asString());
		
		
	}

}
