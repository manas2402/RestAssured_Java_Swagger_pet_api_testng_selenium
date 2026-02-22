package com.api.tests;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.testng.Assert;
import org.testng.annotations.Test;

//import com.api.base.AuthService;
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class LoginAPITest2 {
	@Test(description = "Verify if login API is working... ")
	public void loginTest() {
		Response response = given().baseUri("https://petstore.swagger.io/v2/")
				.header("Content-Type","application/json")
				.body("{\"id\": 0,\"username\": \"string\",\"firstName\": \"string\",\"lastName\": \"string\",\"email\": \"string\",\"password\": \"string\",\"phone\": \"string\",\"userStatus\": 0}")
				.post("user/user");
	//	Response response = z.post("user");
		System.out.println(response.asPrettyString());
	}
}
