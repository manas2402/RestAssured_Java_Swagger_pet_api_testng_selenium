package com.api.tests;

import java.util.Arrays;

import org.testng.Assert;
import org.testng.annotations.*;
import com.api.base.AuthService;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;
import io.restassured.response.Response;

@Listeners(com.api.listeners.TestListener.class)
public class LoginAPITest3 {
	
	
	@Test(description="Verify if login API is working... ")
	public void loginTest() {
//		LoginRequest LoginRequest = new LoginRequest("uday1234","uday1234");
		LoginRequest loginRequest = new LoginRequest(1,"Tuffy","Manas","Tripathi","manastests222@gmail.com","tests222","+9146846",1);
		AuthService authService = new AuthService();
		Response response = authService.login(loginRequest);
		LoginResponse loginResponse = response.as(LoginResponse.class);
		
		System.out.println(response.asPrettyString());
		System.out.println(loginResponse.getType());
		System.out.println(loginResponse.getMessage());
		
		Assert.assertEquals(loginResponse.getType(),"unknown");
	}
}
