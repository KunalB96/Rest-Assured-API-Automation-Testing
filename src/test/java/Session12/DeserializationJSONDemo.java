package Session12;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;
import utilities.ConfigReader;

public class DeserializationJSONDemo {

	@Test
	public void creatUser() {
		// Get RequestSpecification Reference
		RequestSpecification requestSpec = RestAssured.given();

		// Specify base uri
		requestSpec.baseUri("https://reqres.in");
		requestSpec.basePath("/api/users");
		
		//create request body
		JSONObject jsonData = new JSONObject();
		jsonData.put("name", "Hritik");
		jsonData.put("job", "QA");
	
		
		//perform post request
	//	Response response = requestSpec.contentType(ContentType.JSON).
	//	body(jsonData.toJSONString())
	//	.post();
		
		Response response = requestSpec
			    .header("x-api-key", ConfigReader.getProperty("apiKey"))
			    .contentType(ContentType.JSON)
			    .body(jsonData.toJSONString())
			    .post();
		
		
		ResponseBody responseBody = response.getBody();
		
		System.out.println(response.asPrettyString());

		Assert.assertEquals(
		    response.getStatusCode(),
		    201,
		    "User creation failed");
		
		//Deserialize responseBody i.e. Json responseBody to class object
		
		//Class<T> is a generic form of any class of type T which is also referred to as template class.
		
		JSONPostRequestResponse responseClass = responseBody.as(JSONPostRequestResponse.class);
		
		
		Assert.assertEquals(responseClass.name, "Hritik","check for name");  
		Assert.assertEquals(responseClass.job, "QA","check for job");
	
	}
}
