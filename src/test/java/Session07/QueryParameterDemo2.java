package Session07;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.List;

public class QueryParameterDemo2 {

    @Test
    public void filterData() {

        Response response = RestAssured
                .given()
                .baseUri("https://api.restful-api.dev")
                .basePath("/objects")
                .queryParam("id", 3)
                .queryParam("id", 5)
                .queryParam("id", 10)
                .when()
                .get()
                .then()
                .statusCode(200)
                .extract()
                .response();

        System.out.println("Response Body: " + response.asString());

        // Since response is array
        List<String> ids = response.jsonPath().getList("id");

        System.out.println("IDs returned: " + ids);

        Assert.assertTrue(ids.contains("3"));
        Assert.assertTrue(ids.contains("5"));
        Assert.assertTrue(ids.contains("10"));
    }
}