package Session19;

import java.util.List;

import org.json.simple.JSONObject;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utilities.ConfigReader;

public class CRUD_API_TESTING1 {
	
	public String apiKey;
	public String baseUrl;

    @BeforeClass
    public void setup() {

        ConfigReader configReader = new ConfigReader();

        apiKey = configReader.getProperty("apiKey");
        baseUrl = configReader.getProperty("baseUrl");

        RestAssured.baseURI = baseUrl;

        System.out.println("Inside BeforeClass");
        System.out.println("API Key  : " + apiKey);
        System.out.println("Base URL : " + baseUrl);
        
    }
    
    
  //1. GET Request - Get Single User
    @Test
    public void getSingleUser() {

        Response response =
                RestAssured.given()
                        .header("x-api-key", apiKey)

                .when()
                        .get("/api/users/2");

        response.prettyPrint();

        // Verify Status Code
        Assert.assertEquals(
                response.statusCode(),
                200,
                "Check for status code");

        // Verify User Details
        int userId = response.jsonPath().getInt("data.id");
        String firstName = response.jsonPath().getString("data.first_name");
        String lastName = response.jsonPath().getString("data.last_name");
        String email = response.jsonPath().getString("data.email");

        System.out.println("User ID    : " + userId);
        System.out.println("First Name : " + firstName);
        System.out.println("Last Name  : " + lastName);
        System.out.println("Email      : " + email);

        Assert.assertEquals(userId, 2);
        Assert.assertEquals(firstName, "Janet");
        Assert.assertEquals(lastName, "Weaver");
    }
    
    
  //1. GET Request - Get Users List
    @Test
    public void getUsers() {

        Response response =
                RestAssured.given()
                        .header("x-api-key", apiKey)
                        .queryParam("page", 2)
                .when()
                        .get("/api/users");

        response.prettyPrint();

        Assert.assertEquals(response.statusCode(), 200);

        String firstName =
                response.jsonPath().getString("data[0].first_name");

        System.out.println("First User = " + firstName);
    }
    
    
   //2. GET Request - Get Users List
    @Test
    public void getUsersList() {

        Response response =
                RestAssured.given()
                        .header("x-api-key", apiKey)
                        .queryParam("page", 2)

                .when()
                        .get("/api/users");

        System.out.println("Response Body:");
        response.prettyPrint();

        // Verify Status Code
        Assert.assertEquals(
                response.statusCode(),
                200,
                "Check for status code");

        // Verify Page Number
        int page = response.jsonPath().getInt("page");
        Assert.assertEquals(page, 2);

        // Verify Total Users
        int totalUsers = response.jsonPath().getInt("total");
        System.out.println("Total Users = " + totalUsers);

        // Verify First User First Name
        String firstName =
                response.jsonPath().getString("data[0].first_name");

        System.out.println("First User Name = " + firstName);

        Assert.assertNotNull(firstName);

        // Print All User Names
        List<String> firstNames =
                response.jsonPath().getList("data.first_name");

        System.out.println("===== Users List =====");

        for(String name : firstNames) {
            System.out.println(name);
        }

        // Verify user exists
        Assert.assertTrue(
                firstNames.contains("Michael"),
                "Michael user not found");
    }
    
    
  //3. POST Request - Create User
    @Test
    public void createUser() {

        JSONObject payload = new JSONObject();

        payload.put("name", "Kunal");
        payload.put("job", "QA Engineer");

        Response response =
                RestAssured.given()
                        .header("x-api-key", apiKey)
                        .contentType(ContentType.JSON)
                        .body(payload.toJSONString())
                .when()
                        .post("/api/users");

        response.prettyPrint();

        Assert.assertEquals(response.statusCode(), 201);

        Assert.assertEquals(
                response.jsonPath().getString("name"),
                "Kunal");
    }

    
    
  //4. PUT Request - Update User
    @Test
    public void updateUser() {

        JSONObject payload = new JSONObject();

        payload.put("name", "Anil");
        payload.put("job", "Automation Lead");

        Response response =
                RestAssured.given()
                        .header("x-api-key", apiKey)
                        .contentType(ContentType.JSON)
                        .body(payload.toJSONString())
                .when()
                        .put("/api/users/2");

        response.prettyPrint();

        Assert.assertEquals(response.statusCode(), 200);

        Assert.assertEquals(
                response.jsonPath().getString("name"),
                "Anil");
    }
    
    
    
  //5. PATCH Request
    @Test
    public void patchUser() {

        JSONObject payload = new JSONObject();

        payload.put("job", "Senior QA");

        Response response =
                RestAssured.given()
                        .header("x-api-key", apiKey)
                        .contentType(ContentType.JSON)
                        .body(payload.toJSONString())
                .when()
                        .patch("/api/users/2");

        response.prettyPrint();

        Assert.assertEquals(response.statusCode(), 200);

        Assert.assertEquals(
                response.jsonPath().getString("job"),
                "Senior QA");
    }
    
    
  //6. DELETE Request
    @Test
    public void deleteUser() {

        Response response =
                RestAssured.given()
                        .header("x-api-key", apiKey)
                .when()
                        .delete("/api/users/2");

        System.out.println("Status Code = "
                + response.statusCode());

        Assert.assertEquals(response.statusCode(), 204);
    }
}
