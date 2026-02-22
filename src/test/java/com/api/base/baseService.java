package com.api.base;

//import com.api.models.request.LoginRequest;

import static io.restassured.RestAssured.*;
import com.api.filters.*;
import com.api.models.request.LoginRequest;
import com.api.models.request.ProfileRequest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class baseService {

	private static final String BASE_URL="https://petstore.swagger.io";
	private RequestSpecification requestSpecification;
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//
//	}
	
	static {
		RestAssured.filters(new LoggingFilter());
	}
	public baseService() {
		requestSpecification = given().baseUri(BASE_URL);
		
	}
	
//	protected Response postRequest(Object loginRequest, String endpoint) {
//		return requestSpecification.contentType(ContentType.JSON).body(payload).post(endpoint);
//	}
	protected Response postRequest(Object payload, String endpoint) {
		return requestSpecification.contentType(ContentType.JSON).body(payload).post(endpoint);
	}
	protected Response putRequest(Object payload, String endpoint) {
		return requestSpecification.contentType(ContentType.JSON).body(payload).put(endpoint);
	}
	protected Response getRequest(String endpoint) {
		return requestSpecification.get(endpoint);
	}
	

}
