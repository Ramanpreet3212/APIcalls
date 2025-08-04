package mycalls;

import java.io.IOException;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class UsersTestApiCalls {
	
	@Test
	public void getAllUsers() throws IOException {

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Accept", "*/*")
				.header("Connection", "keep-alive").when().get("https://fakestoreapi.com/users");
		System.out.println(response.getBody().asPrettyString());
	}

	@Test
	public void addNewUser() throws IOException {

		String requestBody = "{\r\n"
				+ "\"id\": 0,\r\n"
				+ "\"username\": \"string\",\r\n"
				+ "\"email\": \"string\",\r\n"
				+ "\"password\": \"string\"\r\n"
				+ "}";

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Accept", "*/*")
				.header("Connection", "keep-alive").body(requestBody).when().post("https://fakestoreapi.com/users");
		System.out.println(response.getBody().asPrettyString());
	}

	@Test
	public void getSingleUser() throws IOException {

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Accept", "*/*")
				.when().get("https://fakestoreapi.com/users/1");
		System.out.println(response.getBody().asPrettyString());
	}

	@Test
	public void updateUser() throws IOException {

		String responseBody = "{\r\n"
				+ "\"id\": 0,\r\n"
				+ "\"username\": \"string\",\r\n"
				+ "\"email\": \"string\",\r\n"
				+ "\"password\": \"string\"\r\n"
				+ "}";
		Response response = RestAssured.given().header("Content-Type", "application/json").body(responseBody).when()
				.put("https://fakestoreapi.com/users/1");
		System.out.println(response.getBody().asPrettyString());
	}

	@Test
	public void deleteCart() throws IOException {
		Response response = RestAssured.given().header("Content-Type", "application/json")
				.header("Connection", "keep-alive").when().delete("https://fakestoreapi.com/users/1");
		System.out.println(response.getBody().asPrettyString());
	}

}
