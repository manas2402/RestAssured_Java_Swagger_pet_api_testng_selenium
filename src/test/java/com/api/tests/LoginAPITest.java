package com.api.tests;

import org.testng.annotations.Test;

//import com.api.base.AuthService;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class LoginAPITest {
	
	@Test(description="Verify if login API is working... ")
	public void loginTest() {
//		AuthService authService = new AuthService();
//		Response response = authService.login("{\"username\":\"uday1234\",\"password\": \"uday1234\"}");
//		System.out.println(response.asPrettyString());
		RestAssured.baseURI="https://petstore.swagger.io/v2/";
		RequestSpecification x  = RestAssured.given();
		RequestSpecification y = x.header("Content-Type","application/json");
		RequestSpecification z = y.body("{\"id\": 0,\"username\": \"string\",\"firstName\": \"string\",\"lastName\": \"string\",\"email\": \"string\",\"password\": \"string\",\"phone\": \"string\",\"userStatus\": 0}");
		Response response = z.post("user");
		System.out.println(response.asPrettyString());
	}
}