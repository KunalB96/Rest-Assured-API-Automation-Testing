package Session23;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import Session22.EmployeeAddress;
import Session22.EmployeePojoClass;

public class DemoTestComplexNestedJSONObject {
/*"companyName" :"XYZ Ltd",
"Street": "Arifac Avenue",
	"City": "RK Puram, Delhi",
	"State": "New Delhi",
	"pin code":110066,
"BankAccounts":["HDFC","SBI","AXIS"]*/
	
	@Test
	public void createUser() throws JsonProcessingException
	{
		//create request payload
		NestedJSONPojoClass requestPayload = new NestedJSONPojoClass();
		
		requestPayload.setCompanyName("XYZ Ltd");
		requestPayload.setCity("Arifac Avenue");
		requestPayload.setState("RK Puram, Delhi");
		requestPayload.setPincode("110066");
		
		List<String> banks = new ArrayList<String>();
		banks.add("HDFC");
		banks.add("SBI");
		banks.add("AXIS");
		requestPayload.setBankAccount(banks);
		
		EmployeePojoClass emp1 = new EmployeePojoClass();
		EmployeePojoClass emp2 = new EmployeePojoClass();
		EmployeePojoClass emp3 = new EmployeePojoClass();

		emp1.setFirstname("Suresh");
		emp1.setLastname("Mehra");
		emp1.setGender("Male");
		emp1.setAge(35);
		emp1.setSalary(10000.56);
		
		EmployeeAddress emp1Address = new EmployeeAddress();
		emp1Address.setStreet("Park Avenue");
		emp1Address.setCity("vijaywada");
		emp1Address.setState("Andhra Pradesh");
		emp1Address.setPincode(530012);	
		emp1.setAddress(emp1Address);
		
		
		emp2.setFirstname("Amit");
		emp2.setLastname("Sharma");
		emp2.setGender("Male");
		emp2.setAge(30);
		emp2.setSalary(34000);
		
		EmployeeAddress emp2Address = new EmployeeAddress();
		emp2Address.setStreet("Plot 7");
		emp2Address.setCity("vijaywada");
		emp2Address.setState("Andhra Pradesh");
		emp2Address.setPincode(530012);	
		emp2.setAddress(emp2Address);
		
		

		emp3.setFirstname("Ashish");
		emp3.setLastname("Das");
		emp3.setGender("Male");
		emp3.setAge(39);
		emp3.setSalary(55000);
		
		EmployeeAddress emp3Address = new EmployeeAddress();
		emp3Address.setStreet("Plot 8");
		emp3Address.setCity("Dwarka");
		emp3Address.setState("New Delhi");
		emp3Address.setPincode(110066);	
		emp3.setAddress(emp3Address);
		
		List<EmployeePojoClass> employees = new ArrayList<EmployeePojoClass>();
		employees.add(emp1);
		employees.add(emp2);
		employees.add(emp3);
		
		requestPayload.setEmployeeList(employees);
		
		//Convert Class object to JSON Object as String    --------serialization
		ObjectMapper objectMapper = new ObjectMapper();
		
		String payload = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(requestPayload);
		
		
		RequestSpecification requestSpec = RestAssured.given();
		
		//specify URL
		requestSpec.baseUri("http://httpbin.org/post");
		
		//specify content type and request payload
		requestSpec.contentType(ContentType.JSON);
		requestSpec.body(payload);
		Response response = requestSpec.post();
		
		System.out.println("------------response body-----------------");
		response.prettyPrint();
		
		Assert.assertEquals(response.statusCode(), 200, "check for status code.");
		
		

		 // Deserialization
		// Deserialization
		NestedJSONPojoClass responseObj =
		        objectMapper.readValue(payload, NestedJSONPojoClass.class);

		System.out.println("Company Name : " + responseObj.getCompanyName());
		System.out.println("City         : " + responseObj.getCity());
		System.out.println("State        : " + responseObj.getState());
		System.out.println("Pincode      : " + responseObj.getPincode());

		System.out.println("\nBank Accounts:");
		for (String bank : responseObj.getBankAccount()) {
		    System.out.println(bank);
		}

		System.out.println("\nEmployees:");

		for (EmployeePojoClass emp : responseObj.getEmployeeList()) {

		    System.out.println("----------------------");
		    System.out.println("First Name : " + emp.getFirstname());
		    System.out.println("Last Name  : " + emp.getLastname());
		    System.out.println("Gender     : " + emp.getGender());
		    System.out.println("Age        : " + emp.getAge());
		    System.out.println("Salary     : " + emp.getSalary());

		    System.out.println("Street     : " + emp.getAddress().getStreet());
		    System.out.println("City       : " + emp.getAddress().getCity());
		    System.out.println("State      : " + emp.getAddress().getState());
		    System.out.println("Pincode    : " + emp.getAddress().getPincode());
		}

		Assert.assertEquals(responseObj.getCompanyName(), "XYZ Ltd");
		Assert.assertEquals(responseObj.getEmployeeList().get(0).getFirstname(), "Suresh");
		Assert.assertEquals(responseObj.getEmployeeList().get(2).getAddress().getCity(), "Dwarka");
		
	}
}