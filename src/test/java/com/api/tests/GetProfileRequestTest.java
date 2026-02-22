package com.api.tests;

import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.base.UserProfileManagementService;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;

import io.restassured.response.Response;

public class GetProfileRequestTest {
	@Test
	public void getProfielInfoTest() {
		AuthService authService = new AuthService();
		Response response = authService.login(new LoginRequest(1,"Tuffy","Manas","Tripathi","manastests222@gmail.com","tests222","+9146846",1));
		LoginResponse loginResponse = response.as(LoginResponse.class);
		System.out.println(loginResponse.getType());
		
		
		UserProfileManagementService userProfileManagementService = new UserProfileManagementService();
		UserProfileResponse userProfileResponse = response.as(UserProfileResponse.class);
		System.out.println(userProfileResponse);
	}
}
