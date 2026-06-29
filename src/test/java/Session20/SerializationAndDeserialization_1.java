package Session20;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utilities.ConfigReader;

public class SerializationAndDeserialization_1 {

    String apiKey;
    String baseUrl;

    @BeforeClass
    public void setup() {

        ConfigReader configReader = new ConfigReader();

        apiKey = configReader.getProperty("apiKey");
        baseUrl = configReader.getProperty("baseUrl");

        RestAssured.baseURI = baseUrl;

        System.out.println("API Key : " + apiKey);
        System.out.println("Base URL : " + baseUrl);
    }

    @Test
    public void createUserUsingSerialization() throws JsonProcessingException {

        // Create POJO Object
        Employee emp1 = new Employee();

        emp1.setFirstName("Suresh");
        emp1.setLastname("Mehra");
        emp1.setGender("Male");
        emp1.setAge(35);
        emp1.setSalary(10000.00);

        // Serialization
        ObjectMapper objMapper = new ObjectMapper();

        String employeeJSON =
                objMapper.writerWithDefaultPrettyPrinter()
                         .writeValueAsString(emp1);

        System.out.println("Serialized JSON:");
        System.out.println(employeeJSON);

        // POST Request
        Response response =
                RestAssured.given()
                        .header("x-api-key", apiKey)
                        .contentType(ContentType.JSON)
                        .body(employeeJSON)
                .when()
                        .post("/api/users");

        System.out.println("Response:");
        response.prettyPrint();

        // Validation
        Assert.assertEquals(response.statusCode(), 201);

        // Deserialization
        Employee emp2 =
                objMapper.readValue(employeeJSON, Employee.class);

        System.out.println("----------- Deserialized Object -----------");

        System.out.println("First Name : " + emp2.getFirstName());
        System.out.println("Last Name  : " + emp2.getLastname());
        System.out.println("Gender     : " + emp2.getGender());
        System.out.println("Age        : " + emp2.getAge());
        System.out.println("Salary     : " + emp2.getSalary());

        Assert.assertEquals(emp2.getFirstName(), "Suresh");
        Assert.assertEquals(emp2.getLastname(), "Mehra");
    }
}