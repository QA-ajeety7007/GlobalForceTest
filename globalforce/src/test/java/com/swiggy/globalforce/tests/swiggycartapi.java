package com.swiggy.globalforce.tests;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class swiggycartapi 

{
	@BeforeClass
    public void url() 
	{
        RestAssured.baseURI = "https://www.swiggy.com";  // Base URL
    }
	
	 @Test(priority=1)
	  public void login() 
	 {
		 Response response = RestAssured
	                .given()
	                .header("Content-Type", "application/json") 
	                .header("cookie","_device_id=513cda23-018e-cc93-993e-a52868d57289; Max-Age=31536000; Domain=www.swiggy.com; Path=/; Expires=Mon, 07 Sep 2026 20:08:46 GMT; HttpOnly; Secure")
	                .when().post("https://www.swiggy.com/dapi/auth/signin-with-check\n" + "")  
	                .then()
	                .extract().response();
	        		response.then().log().body();
	        		 System.out.println("Response Body: " + response.asPrettyString());

				       // With the help of assertion we will validate
				     Assert.assertEquals(response.statusCode(), 200, "Status Code should be 200");
	        		
	 }
	 
		  @Test(priority=3)
			  public void Cart() {
			        Response response = RestAssured
			                .given()
			                .header("Content-Type", "application/json") 
			                .header("cookie","_is_logged_in", "1")
			                .when().get("https://www.swiggy.com/dapi/cart")  
			                .then()
			                .extract().response();
			        		response.then().log().body();
			        		
			        // It will print in json in console
			        System.out.println("Response Body: " + response.asPrettyString());

			        // With the help of assertion we will validate
			        Assert.assertEquals(response.statusCode(), 200, "Status Code should be 200");
			        Assert.assertTrue(response.asString().contains("cart"), "Response should contain cart data");   
		  }
		  @Test(priority=2)
		  public void testRestaurantListing() {
		        // Base URI
		        RestAssured.baseURI = "https://www.swiggy.com";

		        // API Call
		        Response response = RestAssured
		                .given()
		                .header("Content-Type", "application/json")
		                .when()
		                .get("/dapi/restaurants/list/v5?lat=28.63270&lng=77.21980&is-seo-homepage-enabled=true&page_type=DESKTOP_WEB_LISTING")
		                .then()
		                .extract().response();

		        // Print Response
		        System.out.println("Response: " + response.asPrettyString());

		        // Validations
		        Assert.assertEquals(response.statusCode(), 200, "Status code should be 200");

		        //  Validation
		        Assert.assertTrue(response.asString().contains("restaurants"), "Response should contain 'restaurants'");

		        // Finding restaurant name with kfc
		        String Restaurantname = response.jsonPath().getString("KFC");
		        System.out.println("Restaurant Name: " + Restaurantname);

		       
		    }
}
