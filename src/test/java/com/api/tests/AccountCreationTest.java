package com.api.tests;

import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.SignUpRequest;

import io.restassured.response.Response;

public class AccountCreationTest {
	@Test(description="Verify if login API is working... ")
	public void createAccountTest() {
		
		SignUpRequest signUpRequest = new SignUpRequest.Builder().ID(0)
		.petID(0)
		.Quantity(0)
		.ShipDate("2026-02-21T19:12:45.925+0000")
		.Status("placed")
		.Complete(false)
		.build();
		
		AuthService authService = new AuthService();
		Response response = authService.signUp(signUpRequest);
		System.out.println(response.asPrettyString());
	}
}
