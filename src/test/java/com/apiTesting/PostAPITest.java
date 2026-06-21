package com.apiTesting;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class PostAPITest {
	@Test
	public void postRequestTest() {
		//Create JSON Object
		JSONObject request = new JSONObject();
		
		request.put("Id", "101");
		request.put("Name", "Keshav");
		request.put("Role", "QA Tester");
		
		//Send POST Request
		Response response = RestAssured
				.given()
				.header("Content-Type", "application/json")
				.body(request.toString())
				//.post("https://reqres.in/api/users");
				.post("https://jsonplaceholder.typicode.com/posts");
		
		//Print status Code
		System.out.println("Status Code: " + response.getStatusCode());
		
		//Print Response
		System.out.println("Response : ");
		System.out.println(response.asPrettyString());
		
		//Print Response Body
		System.out.println("Response Body : ");
		System.out.println(response.getBody().asString());
		
		//Print Status Line
		System.out.println("Status Line : " + response.getStatusLine());
		
		//print content type
		System.out.println("Content Type : " + response.getContentType());
		
		//print response time
		System.out.println("Response Time : " + response.getTime() + " ms");
	}
}