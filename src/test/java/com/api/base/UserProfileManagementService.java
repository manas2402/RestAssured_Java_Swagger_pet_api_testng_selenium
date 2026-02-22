package com.api.base;

import com.api.models.request.ProfileRequest;

import io.restassured.response.Response;

public class UserProfileManagementService extends baseService{
	
	private static final String BASE_PATH = "v2/user";
	
	public Response getProfile() {
		return getRequest(BASE_PATH+"/Tuffy");
	}
	
	public Response updateProfile(ProfileRequest payload) {
		return putRequest(payload, BASE_PATH+"/Tuffy");
	}

}
