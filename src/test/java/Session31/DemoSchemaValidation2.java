package Session31;

import org.hamcrest.MatcherAssert;
import org.testng.annotations.Test;

import java.io.File;

import io.restassured.module.jsv.JsonSchemaValidator;

public class DemoSchemaValidation2 {
	
	
	// To generate automate schema use "https://www.liquid-technologies.com"
       // OR   "https://transform.tools/json-to-json-schema"
	
	
	@Test
	public void testMethod() {
		
		
		
		String json =  "{\n"
                        + "\"id\":2,\n"
                        + "\"email\":\"janet.weaver@reqres.in\",\n"
                        + "\"first_name\":\"Janet\",\n"
                        + "\"last_name\":\"Weaver\"\n"
                        + "}";
		
	
 //    MatcherAssert.assertThat(json, JsonSchemaValidator.matchesJsonSchema(new File("E:\\JSONData\\Employee_Schema.json")));
	
     
     MatcherAssert.assertThat(json, JsonSchemaValidator.matchesJsonSchemaInClasspath("EmployeeSchema.json"));

				
				
		
	}
}
