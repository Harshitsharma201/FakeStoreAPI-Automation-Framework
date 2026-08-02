package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class LoginTest {

	//Simple Login
	//First Step of API testing
	
	@Test
	public void loginTest() {
	
		Response response=RestAssured.given().baseUri("https://fakestoreapi.com")
				.header("Content-type","application/json")
				.body("{\"username\": \"mor_2314\", \"password\": \"83r5^_\"}")
				.post("/auth/login");
		System.out.println(response.asPrettyString());
		
		Assert.assertEquals(response.statusCode(), 201);
	}
}
