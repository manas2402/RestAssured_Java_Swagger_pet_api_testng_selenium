package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.base.UserProfileManagementService;
import com.api.models.request.LoginRequest;
import com.api.models.request.ProfileRequest;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;

import io.restassured.response.Response;

public class UpdateProfieTest {
	
	@Test
	public void UpdateProfieTest() {
		AuthService authService = new AuthService();
		Response response = authService.login(new LoginRequest(1,"Tuffy","Manas","Tripathi","manastests222@gmail.com","tests222","+9146846",1));
		LoginResponse loginResponse = response.as(LoginResponse.class);
		System.out.print(response.asPrettyString());
	//	System.out.println(response.asPrettyStrin());
		
		UserProfileResponse userProfileResponse = new UserProfileResponse();
//		Assert.assertEquals(UserProfileResponse.getType(),null);
		System.out.print("------------------------------------------------");
		
		ProfileRequest profileRequest = new ProfileRequest.Builder()
				.ID(1)
				.userName("Tuffy")
				.FirstName("Man")
				.LastName("Tripathi")
				.Email("manastests222@gmail.com")
				.Password("Tests222")
				.Phone("+9145678")
				.UserStatus(1)
				.build();
		
		
	}
}
