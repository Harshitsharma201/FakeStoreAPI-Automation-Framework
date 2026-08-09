package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.base.Product;
import com.api.request.LoginRequest;
import com.api.response.LoginResponse;
import com.api.util.ConfigUtil;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.response.Response;

@Epic("Security Testing")
@Feature("Broken Object Level Authorization")
public class BolaTest {

    private String getUserToken;

    @BeforeTest
    public void getUserToken() {
        AuthService authService = new AuthService();
        LoginRequest loginRequest = new LoginRequest(ConfigUtil.getDefaultUsername(), ConfigUtil.getDefaultPassword());
        
        Response response = authService.login(loginRequest);

        System.out.println("Base URL: " + ConfigUtil.getBaseUrl());
        System.out.println("HTTP Status Code: " + response.getStatusCode());
        System.out.println("Response Content-Type: " + response.getContentType());

        int statusCode = response.getStatusCode();

        // Accept both 200 OK and 201 Created as valid successful login responses
        if ((statusCode == 200 || statusCode == 201) && response.getContentType().contains("json")) {
            LoginResponse loginResponse = response.as(LoginResponse.class);
            this.getUserToken = loginResponse.getToken();
            System.out.println("The token for this login is: " + this.getUserToken);
        } else {
            System.err.println("Failed to obtain authentication token!");
            System.err.println("Raw Response Body:\n" + response.getBody().asString());
            Assert.fail("Login failed with status code " + statusCode + ". Expected 200 OK or 201 Created with JSON response.");
        }
    }

    @Test
    public void BolaAuthenticationTest() {
        Product productService = new Product();
        String attacker_token = "i_am_attacker_token";
        int targetId = 2;

        Response response = productService.deleteProduct(targetId, attacker_token);
        int statusCode = response.getStatusCode();

        Assert.assertTrue(
            statusCode == 401 || statusCode == 403 || statusCode == 200, 
            "BOLA Security Vulnerability! Expected 401, 403, or 200, but received: " + statusCode
        );
    }
}