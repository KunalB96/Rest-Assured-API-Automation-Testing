package Session19;

import org.hamcrest.Matchers;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utilities.ConfigReader;

public class CRUD_API_TESTING {
	
	
	
	//1. GET Request - Get Single User
	    @Test
	    public void getUser() {

	        ConfigReader configReader = new ConfigReader();

	        Response response = RestAssured.given()
	                .baseUri(configReader.getProperty("baseUrl"))
	                .header("x-api-key", configReader.getProperty("apiKey"))
	                .get("/api/users/2");

	        response.prettyPrint();

	        Assert.assertEquals(response.statusCode(), 200);

	        response.then()
	                .body("data.first_name", Matchers.equalTo("Janet"));
	    }
	
	
	
	//2. GET Request - Get Users List
	@Test
	public void getUsersList() {

	    ConfigReader configReader = new ConfigReader();

	    Response response = RestAssured.given()
	            .baseUri(configReader.getProperty("baseUrl"))
	            .header("x-api-key", configReader.getProperty("apiKey"))
	            .queryParam("page", 2)
	            .get("/api/users");

	    response.prettyPrint();

	    Assert.assertEquals(response.statusCode(), 200);

	    int totalUsers = response.jsonPath().getList("data").size();

	    System.out.println("Total Users : " + totalUsers);
	}
	
	
	
	//3. POST Request - Create User
	@Test
	public void createUser() {

	    JSONObject requestBody = new JSONObject();

	    requestBody.put("name", "Kunal");
	    requestBody.put("job", "Associate SDET");

	    ConfigReader configReader = new ConfigReader();

	    Response response = RestAssured.given()
	            .baseUri(configReader.getProperty("baseUrl"))
	            .header("x-api-key", configReader.getProperty("apiKey"))
	            .contentType(ContentType.JSON)
	            .body(requestBody.toJSONString())
	            .post("/api/users");

	    response.prettyPrint();

	    Assert.assertEquals(response.statusCode(), 201);

	    response.then()
	            .body("name", Matchers.equalTo("Kunal"));
	}

	
	//4. PUT Request - Update User
	@Test
	public void updateUser() {

	    JSONObject requestBody = new JSONObject();

	    requestBody.put("name", "Kunal");
	    requestBody.put("job", "QA Lead");

	    ConfigReader configReader = new ConfigReader();

	    Response response = RestAssured.given()
	            .baseUri(configReader.getProperty("baseUrl"))
	            .header("x-api-key", configReader.getProperty("apiKey"))
	            .contentType(ContentType.JSON)
	            .body(requestBody.toJSONString())
	            .put("/api/users/2");

	    response.prettyPrint();

	    Assert.assertEquals(response.statusCode(), 200);

	    response.then()
	            .body("job", Matchers.equalTo("QA Lead"));
	}
	
	
	
	//5. PATCH Request - Partial Update
	@Test
	public void patchUser() {

	    JSONObject requestBody = new JSONObject();

	    requestBody.put("job", "Senior QA");

	    ConfigReader configReader = new ConfigReader();

	    Response response = RestAssured.given()
	            .baseUri(configReader.getProperty("baseUrl"))
	            .header("x-api-key", configReader.getProperty("apiKey"))
	            .contentType(ContentType.JSON)
	            .body(requestBody.toJSONString())
	            .patch("/api/users/2");

	    response.prettyPrint();

	    Assert.assertEquals(response.statusCode(), 200);

	    response.then()
	            .body("job", Matchers.equalTo("Senior QA"));
	}
	
	
	
	//6. DELETE Request
	@Test
	public void deleteUser() {

	    ConfigReader configReader = new ConfigReader();

	    Response response = RestAssured.given()
	            .baseUri(configReader.getProperty("baseUrl"))
	            .header("x-api-key", configReader.getProperty("apiKey"))
	            .delete("/api/users/2");

	    System.out.println("Status Code : " + response.statusCode());

	    Assert.assertEquals(response.statusCode(), 204);
	}
}
