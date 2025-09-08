package com.swiggy.globalforce.tests;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GetUserTest 
{

    @Test
    public void testGetUser() 
    {
        Response response = RestAssured
                .given()
                .when()
                .get("https://restful-booker.herokuapp.com/booking")
                .then()
                .extract().response();

        System.out.println("Response: " + response.asPrettyString());

        // With the help of assertion we will validate  
        Assert.assertEquals(response.getStatusCode(), 200, "Status Code not matched");
        //Assert.assertTrue(response.asString().contains("janet"));
        
    }  
}