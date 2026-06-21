package com.apiTesting;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class PostAPIBDD {
	@Test
	public void postRequestBDD() {
		JSONObject request = new JSONObject();
		
		request.put("Title", "Test Post");
		request.put("body", "API Testing");
		request.put("UserID", 1);
		
		Response response = RestAssured
				.given()
				.header("Content-Type", "application/json")
				.body(request.toString())
				
				.when()
				//.post("https://reqres.in/api/users")
				.post("https://jsonplaceholder.typicode.com/posts")
				
				.then().extract().response();
		
		//Print status Code
		System.out.println("Status Code: " + response.getStatusCode());
				
		//Print Response
		System.out.println("Response Body: ");
		System.out.println(response.asPrettyString());
				
		//Print Status Line
		System.out.println("Status Line : " + response.getStatusLine());
				
		//print content type
		System.out.println("Content Type : " + response.getContentType());
				
		//print response time
		System.out.println("Response Time : " + response.getTime() + " ms");
		
	}
}
