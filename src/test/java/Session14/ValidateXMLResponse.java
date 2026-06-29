	package Session14;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.List;

import org.hamcrest.Matchers;

public class ValidateXMLResponse {
	
	@Test(enabled=true)
	public void GetTravellersData()
	{
		
		// Get RequestSpecification Reference
				RequestSpecification requestSpec = RestAssured.given();
				
				// Specify base uri
				requestSpec.baseUri("https://restapi.adequateshop.com");
				requestSpec.basePath("/api/Traveler");
				
				//add query parameter
				requestSpec.queryParam("page","1");
				
				//specify header
				requestSpec.header("accept", "application/xml");
	
				//perform post request
				Response response = requestSpec.get();
				
				response.prettyPrint();
		
				//Approach 1
				
			 //   response.then().body("TravelerinformationResponse.travelers.Travelerinformation[2].name", Matchers.equalTo("vano"));

			
	
			    //Approch2
			    XmlPath objXmlPAth = new XmlPath(response.asString());
			    
			    String travellerName = objXmlPAth.get("TravelerinformationResponse.travelers.Travelerinformation[2].name").toString();
			    Assert.assertEquals(travellerName, "vano","check for traveller name.");
	
			    //verify total travelers to be 10
			    
			    List<String> listOfTravellers = objXmlPAth.getList("TravelerinformationResponse.travelers.Travelerinformation");
	
			    int totalTravelerCount = listOfTravellers.size();
			    
			    Assert.assertEquals(totalTravelerCount, 10,"check for total no. of traveller");
			    
			    
			    //verify for name vano in travellers list
			    List<String> listOfTravellersName = objXmlPAth.getList("TravelerinformationResponse.travelers.Travelerinformation.name");
			    
			    //print all the names in the travellers list
			    
			    boolean found = false;
			    for(String taveller: listOfTravellersName)
			    {
			    	System.out.println(taveller);
			    	
			    	if(taveller.equals("vano"))
			    	{
			    		found = true;
			    		break;
			    	}
			    }
			    
			    Assert.assertEquals(found, true);		    
	}
	
	
	
	//Other code if above not working
	@Test
	public void validateXmlResponse() {

	    Response response = RestAssured
	            .given()
	            .get("https://www.w3schools.com/xml/simple.xml");

	    Assert.assertEquals(response.getStatusCode(), 200);

	    XmlPath xmlPath = new XmlPath(response.asString());

	    String foodName = xmlPath.getString("breakfast_menu.food[0].name");

	    Assert.assertEquals(foodName, "Belgian Waffles");

	    List<String> foods = xmlPath.getList("breakfast_menu.food.name");

	    Assert.assertTrue(foods.contains("Strawberry Belgian Waffles"));

	    Assert.assertEquals(foods.size(), 5);
	}
	
	
	
	@Test
	public void validateXmlResponse1() {

	    Response response = RestAssured
	            .given()
	            .accept(ContentType.XML)
	            .get("https://www.w3schools.com/xml/simple.xml");

	    System.out.println("Status Code: " + response.getStatusCode());
	    System.out.println("Content Type: " + response.getContentType());

	    response.prettyPrint();

	    Assert.assertEquals(response.getStatusCode(), 200);

	    Assert.assertTrue(
	            response.getContentType().contains("xml"),
	            "Response is not XML"
	    );

	    XmlPath xmlPath = new XmlPath(response.asString());

	    String firstFood = xmlPath.getString("breakfast_menu.food[0].name");

	    Assert.assertEquals(firstFood, "Belgian Waffles");

	    List<String> foodNames =
	            xmlPath.getList("breakfast_menu.food.name");

	    Assert.assertEquals(foodNames.size(), 5);

	    Assert.assertTrue(
	            foodNames.contains("Strawberry Belgian Waffles")
	    );

	    for (String food : foodNames) {
	        System.out.println(food);
	    }
	}

	@Test(enabled=true)
	public void AddPet()
	{
		
		String xmlRequestData = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"
				+ "<pet>\n"
				+ "	<id>10</id>\n"
				+ "	<name>doggie</name>\n"
				+ "	<category>\n"
				+ "		<id>1</id>\n"
				+ "		<name>Dogs</name>\n"
				+ "	</category>\n"
				+ "	<photoUrls>\n"
				+ "		<photoUrl>string</photoUrl>\n"
				+ "	</photoUrls>\n"
				+ "	<tags>\n"
				+ "		<tag>\n"
				+ "			<id>0</id>\n"
				+ "			<name>string</name>\n"
				+ "		</tag>\n"
				+ "	</tags>\n"
				+ "	<status>available</status>\n"
				+ "</pet>";
	
		
		
		String jsonData = "{\n"
				+ "  \"id\": 10,\n"
				+ "  \"name\": \"doggie\",\n"
				+ "  \"category\": {\n"
				+ "    \"id\": 1,\n"
				+ "    \"name\": \"Dogs\"\n"
				+ "  },\n"
				+ "  \"photoUrls\": [\n"
				+ "    \"string\"\n"
				+ "  ],\n"
				+ "  \"tags\": [\n"
				+ "    {\n"
				+ "      \"id\": 0,\n"
				+ "      \"name\": \"string\"\n"
				+ "    }\n"
				+ "  ],\n"
				+ "  \"status\": \"available\"\n"
				+ "}";   
		
		
		// Get RequestSpecification Reference
		RequestSpecification requestSpec = RestAssured.given();
		
		// Specify base uri
		requestSpec.baseUri("https://petstore3.swagger.io");
		requestSpec.basePath("/api/v3/pet");
		
	//	for json data
		requestSpec.header("accept", "application/json");
		requestSpec.header("Content-Type", "application/json");
		requestSpec.body(jsonData);
		
		
		//for xml data
//		requestSpec.header("accept", "application/xml");
//		requestSpec.header("Content-Type", "application/xml");
//		requestSpec.body(xmlRequestData);
		
		requestSpec.log().all();
		
		//perform post request
		Response response = requestSpec.log().all().post();
		
		response.then().log().all();
		
		System.out.println("Status Code: " + response.statusCode());
		
		response.prettyPrint();
		
		
		//verify status code
		Assert.assertEquals(response.statusCode()/*actual status code */, 200/*expected status code */,"check for status code");

		response.then().body("Pet.name", Matchers.equalTo("doggie"));	
	
		
	}
	
	
}
