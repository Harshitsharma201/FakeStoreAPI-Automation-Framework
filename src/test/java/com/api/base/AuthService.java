package com.api.base;

import com.api.request.LoginRequest;

import io.restassured.response.Response;

public class AuthService extends Base {

	private static final String BASE_PATH="/auth/login";
	
	public Response login(String userName, String passWord) {
		return post(userName, passWord,BASE_PATH) ;
		
	}
	public Response login(LoginRequest loginRequest) {
		// TODO Auto-generated method stub
		return post(loginRequest,BASE_PATH);
	}

}
