package mycalls;

import java.io.IOException;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ProductTestApiCalls {

	@Test
	public void getAllProducts() throws IOException {

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Accept", "*/*")
				.when().get("https://fakestoreapi.com/products");
		System.out.println(response.getBody().asPrettyString());

	}

	@Test
	public void addProduct() throws IOException {

		String requestBody = "{\r\n" + "\"id\": 0,\r\n" + "\"title\": \"string\",\r\n" + "\"price\": 0.1,\r\n"
				+ "\"description\": \"string\",\r\n" + "\"category\": \"string\",\r\n"
				+ "\"image\": \"http://example.com\"\r\n" + "}";

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Accept", "*/*")
				.body(requestBody).when().post("https://fakestoreapi.com/products");

		System.out.println(response.getBody().asPrettyString());

	}

	@Test
	public void getSingleProduct() throws IOException {

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Accept", "*/*")
				.when().get("https://fakestoreapi.com/products/1");
		System.out.println(response.getBody().asPrettyString());
	}

	@Test
	public void updateProduct() throws IOException {

		String requestBody = "{\r\n" + "\"id\": 0,\r\n" + "\"title\": \"string\",\r\n" + "\"price\": 0.1,\r\n"
				+ "\"description\": \"string\",\r\n" + "\"category\": \"string\",\r\n"
				+ "\"image\": \"http://example.com\"\r\n" + "}";

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Accept", "*/*")
				.header("Connection", "keep-alive").body(requestBody).when().put("https://fakestoreapi.com/products/1");
		System.out.println(response.getBody().asPrettyString());

	}

	@Test
	public void deleteProduct() throws IOException {

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Accept", "*/*")
				.header("Connection", "keep-alive").when().delete("https://fakestoreapi.com/products/1");
		System.out.println(response.getBody().asPrettyString());
	}

}
