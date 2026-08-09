package com.api.base;

import io.restassured.response.Response;

public class Product extends Base{

	private static final String BASE_URI="/products";
	
	public Response getAllProducts() {
		return getAll(BASE_URI); 
	}
	
	public Response getProductById(int id) {
		return getById(BASE_URI,id);
	}
	
	public Response postProduct(Object payload) {
		return post(payload,BASE_URI);
	}
	
	public Response deleteProduct(int id) {
		return deleteById(BASE_URI,id);
	}
	
	public Response updateProduct(int id, Object payload) {
		return put(payload,BASE_URI,id);
	}
	
	
	//overloaded methods for authorized access through token.
	public Response getAllProducts(String token) {
		setAuthToken(token);
		return getAll(BASE_URI); 
	}
	
	public Response getProductById(int id,String token) {
		setAuthToken(token);
		return getById(BASE_URI,id);
	}
	
	public Response postProduct(Object payload,String token) {
		setAuthToken(token);
		return post(payload,BASE_URI);
	}
	
	public Response deleteProduct(int id,String token) {
		setAuthToken(token);
		return deleteById(BASE_URI,id);
	}
	public Response updateProduct(int id, Object payload,String token) {
		setAuthToken(token);
		return put(payload,BASE_URI,id);
	}
}
