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
	
	public Response deleteProuct(int id) {
		return deleteById(BASE_URI,id);
	}
	
	public Response updateProduct(int id, Object payload) {
		return put(payload,BASE_URI,id);
	}
}
