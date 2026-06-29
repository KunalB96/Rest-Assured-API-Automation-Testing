package Session07;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class QueryParameterDemo1 {

    @Test
    public void filterData() {

        Response response = RestAssured
                .given()
                .baseUri("https://api.restful-api.dev")
                .basePath("/objects/7")
                .when()
                .get()
                .then()
                .statusCode(200)
                .extract()
                .response();

        String responseBody = response.asString();
        System.out.println("Response Body: " + responseBody);

        JsonPath jsonPath = response.jsonPath();

        String name = jsonPath.get("name");

        Assert.assertEquals(name, "Apple MacBook Pro 16", "Verify object name");
    }
}