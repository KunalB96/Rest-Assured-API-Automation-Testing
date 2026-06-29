package Session24;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DemoJsonInclude {


	@Test
	public void testMethod1() throws JsonProcessingException
	{
		//create payload
		employeePojoClass emp1 = new employeePojoClass();
		emp1.setFirstname("Suresh");
		//emp1.setLastname("Mehra");
		emp1.setGender("Male");
		emp1.setAge(35);
		emp1.setSalary(10000);
		emp1.setMarried(true);

	// Empty array
		String[] hobbies=  new String[2];
		hobbies[0] = "Reading";
		hobbies[1] = "Music";
		emp1.setHobbies(hobbies);
		
		// Empty list
		List<String> degrees= new ArrayList<String>();
		degrees.add("BCA");
		degrees.add("MCA");
		emp1.setDegrees(degrees);
		
		// Empty Map
		Map<String,String> familyMembers = new HashMap<>();
		familyMembers.put("1", "Mother");
		familyMembers.put("2", "Father");
		emp1.setFamilyMembers(familyMembers);

		//convert employee class object to json payload as string   -----Serialization

		ObjectMapper objMapper = new ObjectMapper();

		String employeeJSON = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(emp1);

		System.out.println(employeeJSON);
		
		
		
		
		
		// Deserialize JSON String back to employeePojoClass object

		employeePojoClass emp2 =
		        objMapper.readValue(employeeJSON, employeePojoClass.class);

		System.out.println("\n========== After Deserialization ==========");

		System.out.println("First Name : " + emp2.getFirstname());
		System.out.println("Last Name  : " + emp2.getLastname());
		System.out.println("Gender     : " + emp2.getGender());
		System.out.println("Age        : " + emp2.getAge());
		System.out.println("Salary     : " + emp2.getSalary());
		System.out.println("Married    : " + emp2.isMarried());

		// Print Hobbies
		System.out.println("\nHobbies:");
		for (String hobby : emp2.getHobbies()) {
		    System.out.println(hobby);
		}

		// Print Degrees
		System.out.println("\nDegrees:");
		for (String degree : emp2.getDegrees()) {
		    System.out.println(degree);
		}

		// Print Family Members
		System.out.println("\nFamily Members:");
		for (Map.Entry<String, String> member : emp2.getFamilyMembers().entrySet()) {
		    System.out.println(member.getKey() + " : " + member.getValue());
		}
		
		
		Assert.assertEquals(emp2.getFirstname(), "Suresh");
		Assert.assertNull(emp2.getLastname());   // lastname was not set
		Assert.assertEquals(emp2.getGender(), "Male");
		Assert.assertEquals(emp2.getAge(), 35);
		Assert.assertEquals(emp2.getSalary(), 10000);
		Assert.assertTrue(emp2.isMarried());

		Assert.assertEquals(emp2.getHobbies().length, 2);
		Assert.assertEquals(emp2.getHobbies()[0], "Reading");
		Assert.assertEquals(emp2.getHobbies()[1], "Music");

		Assert.assertEquals(emp2.getDegrees().size(), 2);
		Assert.assertEquals(emp2.getDegrees().get(0), "BCA");
		Assert.assertEquals(emp2.getDegrees().get(1), "MCA");

		Assert.assertEquals(emp2.getFamilyMembers().get("1"), "Mother");
		Assert.assertEquals(emp2.getFamilyMembers().get("2"), "Father");
		


	}
}