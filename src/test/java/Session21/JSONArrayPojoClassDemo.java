package Session21;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import Session20.Employee;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;
import utilities.ConfigReader;

public class JSONArrayPojoClassDemo {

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
	public void createEmployeesJSONArray() throws JsonProcessingException {

		// Create first Employee Object
		Employee emp1 = new Employee();

		emp1.setFirstName("Suresh");
		emp1.setLastname("Mehra");
		emp1.setGender("Male");
		emp1.setAge(30);
		emp1.setSalary(10000.56);

		// Create second Employee Object
		Employee emp2 = new Employee();

		emp2.setFirstName("Ram");
		emp2.setLastname("Singh");
		emp2.setGender("Male");
		emp2.setAge(28);
		emp2.setSalary(34000.56);

		// Create third Employee Object
		Employee emp3 = new Employee();

		emp3.setFirstName("Sita");
		emp3.setLastname("Sisodiya");
		emp3.setGender("Female");
		emp3.setAge(26);
		emp3.setSalary(39000.54);

		// Create List of Employee

		List<Employee> listofEmp = new ArrayList<Employee>();
		listofEmp.add(emp1);
		listofEmp.add(emp2);
		listofEmp.add(emp3);

		// Convert Emplyeee class object to JSON array payload as String  --------Serialization

		ObjectMapper objMapper = new ObjectMapper();

		String jsonArrayPayload = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(listofEmp);

		System.out.println("Emplyeee class object to JSON array payload ");
		System.out.println(jsonArrayPayload);

		// POST Request
		Response response = RestAssured.given().header("x-api-key", apiKey).contentType(ContentType.JSON)
				.body(jsonArrayPayload).when().post("/api/users");

		System.out.println("---------------------Response Body-----------------------------");
		response.prettyPrint();

		// Validation
		Assert.assertEquals(response.statusCode(), 201);
		
		
		
		/*
		//for anotherr website
		//Create Request Specification
		
		RequestSpecification reqSpec = RestAssured.given();
		
		//Specify URL
		reqSpec.baseUri("http://httpbin.org");
		
		reqSpec.contentType(ContentType.JSON);
		reqSpec.body(jsonArrayPayload);
		
		//Perform Post Request
		Response response = reqSpec.post();
		System.out.println("---------------Response Body------------------");
		
		response.prettyPrint();
		
		//Verify the status Code
		Assert.assertEquals(response.statusCode(), 200, "Check for status code");
       
          */
		
		
		
		
   // Convert JSON array payload to  class object  --------Diserialization
	
		ResponseBody responseBody = response.getBody();
		
		JsonPath jsonPathView = responseBody.jsonPath();
		
		
		List<Employee> allEmployees = jsonPathView.getList("",Employee.class);
		
		
		System.out.println("---------------Employees Objects IN Response Body------------------");
		
		for(Employee emp:allEmployees) {
			
			System.out.println(emp.getFirstName()+ " "+ emp.getLastname()+ " "+emp.getGender()+ " "+emp.getAge()+ " "+emp.getSalary());
			
		}
      
	}

}
