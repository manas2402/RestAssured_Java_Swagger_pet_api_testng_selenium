package rest_practise_using_reqres;

import io.restassured.RestAssured;
import io.restassured.RestAssured.*;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class GetUser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.baseURI = "https://reqres.in/api/users";
		given()
	    .when()
	    .get("https://reqres.in/api/users/2")
	    .then()
	    .statusCode(200);
	}

}
