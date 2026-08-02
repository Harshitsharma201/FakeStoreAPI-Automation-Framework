package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.request.LoginRequest;
import com.api.response.LoginResponse;
import com.api.util.ConfigUtil;

import io.restassured.response.Response;

public class LoginTest2 {

    @Test
    public void loginTest() {
        LoginRequest loginRequest = new LoginRequest(ConfigUtil.getDefaultUsername(), ConfigUtil.getDefaultPassword());
        AuthService authService = new AuthService();

        Response response = authService.login(loginRequest);

        // Debug prints
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody().asString());

        // Assert success before deserializing
        Assert.assertEquals(response.getStatusCode(), 201, "API request failed!");

        // Safely map to POJO
        LoginResponse loginResponse = response.as(LoginResponse.class);
        System.out.println("Generated Token: " + loginResponse.getToken());
    }
}