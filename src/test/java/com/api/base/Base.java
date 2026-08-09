package com.api.base;

import com.api.util.ConfigUtil;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Base {

//    private static final String BASE_URI = "https://fakestoreapi.com";
	private String token;
    // Helper method to get a clean request spec every time
    protected RequestSpecification getRequestSpec() {
        RequestSpecification spec= RestAssured.given()
                .baseUri(ConfigUtil.getBaseUrl())
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .filter(new AllureRestAssured());
        
        if (token!=null) {
        	spec.header("Authorization", "Bearer "+ this.token);
        }
        return spec;
    }

    protected void setAuthToken(String token) {
    	this.token=token;
    }
    public Response post(String userName, String password, String endPoint) {
        String jsonBody = String.format("{\"username\":\"%s\",\"password\":\"%s\"}", userName, password);
        return getRequestSpec().body(jsonBody).post(endPoint);
    }

    public Response post(Object payload, String endPoint) {
        return getRequestSpec().body(payload).post(endPoint);
    }
    
    public Response put(Object payload, String endPoint,int id) {
        return getRequestSpec().body(payload).put(endPoint+"/"+id);
    }
    public Response getAll(String endPoint) {
    	return getRequestSpec().get(endPoint);
    }
    
    public Response getById(String endPoint,int id) {
    	return getRequestSpec().get(endPoint+"/"+id);
    }
    
    public Response deleteById(String endPoint,int id) {
    	return getRequestSpec().delete(endPoint+"/"+id);
    }
}