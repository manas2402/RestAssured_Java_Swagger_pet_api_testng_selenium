package com.api.base;

import com.api.models.request.LoginRequest;
import com.api.models.request.SignUpRequest;

//import com.api.models.request.LoginRequest;

import io.restassured.response.Response;

public class AuthService extends baseService {
	private static final String BASE_PATH="/v2/";
	
	public Response login(LoginRequest payload) {
		return postRequest(payload, BASE_PATH+"user");
	}
	
	public Response signUp(SignUpRequest payload) {
		return postRequest(payload, BASE_PATH+"store/order");
	}
}
