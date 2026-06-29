package Session11;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AuthorizationDemoOauth {

	//https://api-m.sandbox.paypal.com/v1/oauth2/token
	
	static String AccessToken;;
	
	@Test
	public void GetAccessToken()
	{
		
		String clientId="";
		String clientSecret="";
		
		
		// Get RequestSpecification Reference
		RequestSpecification requestSpec = RestAssured.given();
		
		// Specify base uri
		requestSpec.baseUri("https://api-m.sandbox.paypal.com");
		requestSpec.basePath("/v1/oauth2/token");
		
		//Basic authorization
		Response response =requestSpec.auth().preemptive().basic(clientId, clientSecret).param("grant_type", "client_credentials").post();
		
		response.prettyPrint();
		
		//print status code & status line
		System.out.println("Response code"+response.statusCode());
	    System.out.println(" Response status line: " + response.statusLine());
	    
	    //validate response code
	    Assert.assertEquals(response.statusCode()/*actual*/, 200/*expected*/,"check for status code");

	   //get accessToken from response body
	    AccessToken = response.getBody().path("access_token");
	    System.out.println("AccessToken: "+AccessToken);
	    
		
	}
	
	
	@Test(dependsOnMethods="GetAccessToken")
	public void  ListInvoice()
	{
		//page=3&page_size=4&total_count_required=true
		Response res = RestAssured.given().auth().oauth2(AccessToken).queryParam("page", 3)
		.queryParam("page_size", 4)
		.queryParam("total_count_required", true)
		.get("https://api-m.sandbox.paypal.com/v1/invoicing/invoices");
		
		System.out.println("\n----------------LIST INVOICE------------------");
		
		res.prettyPrint(); 
		
		//print status code & status line
		System.out.println("Response code"+res.statusCode());
	    System.out.println(" Response status line: " + res.statusLine());
	}
}
