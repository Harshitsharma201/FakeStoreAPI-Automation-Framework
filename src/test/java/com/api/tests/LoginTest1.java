package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.util.ConfigUtil;

import io.restassured.response.Response;

public class LoginTest1 {
	
	//Login with the help of authService and base class.
	//2nd type of Login

	@Test
	public void loginTest() {
		AuthService authService=new AuthService();
		Response response=authService.login(ConfigUtil.getDefaultUsername(), ConfigUtil.getDefaultPassword());
		System.out.println(response.asPrettyString());
		Assert.assertEquals(response.statusCode(), 201);
	}
}
