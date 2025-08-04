package mycalls;

import java.io.IOException;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class CartsTestApiCalls {

	@Test
	public void getCarts() throws IOException {

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Accept", "*/*")
				.header("Connection", "keep-alive").when().get("https://fakestoreapi.com/carts");
		System.out.println(response.getBody().asPrettyString());
	}

	@Test
	public void addNewCart() throws IOException {

		String requestBody = "{\r\n" + "\"id\": 0,\r\n" + "\"userId\": 0,\r\n" + "\"products\": [\r\n" + "{}\r\n"
				+ "]\r\n" + "}";

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Accept", "*/*")
				.header("Connection", "keep-alive").body(requestBody).when().post("https://fakestoreapi.com/carts");
		System.out.println(response.getBody().asPrettyString());
	}

	@Test
	public void getSingleCart() throws IOException {

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Accept", "*/*")
				.when().get("https://fakestoreapi.com/carts/2");
		System.out.println(response.getBody().asPrettyString());
	}

	@Test
	public void updateCart() throws IOException {

		String responseBody = "{\r\n" + "\"id\": 0,\r\n" + "\"userId\": 0,\r\n" + "\"products\": [\r\n" + "{}\r\n"
				+ "]\r\n" + "}";
		Response response = RestAssured.given().header("Content-Type", "application/json").body(responseBody).when()
				.put("https://fakestoreapi.com/carts/1");
		System.out.println(response.getBody().asPrettyString());
	}

	@Test
	public void deleteCart() throws IOException {
		Response response = RestAssured.given().header("Content-Type", "application/json")
				.header("Connection", "keep-alive").when().delete("https://fakestoreapi.com/carts/1");
		System.out.println(response.getBody().asPrettyString());
	}

}
