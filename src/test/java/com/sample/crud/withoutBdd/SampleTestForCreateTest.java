package com.sample.crud.withoutBdd;

import org.json.simple.JSONObject;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import java.util.HashMap;
import java.util.Map;

public class SampleTestForCreateTest {
	
	@Test
	public void postDataToServer() {
		JSONObject jsonObj = new JSONObject();
		jsonObj.put("createdBy", "Aariz");
		jsonObj.put("projectName", "facebook_123");
		jsonObj.put("status", "Created");
		jsonObj.put("teamSize", 0);
	RequestSpecification req=	RestAssured.given();
	req.contentType(ContentType.JSON);
	
	req.body(jsonObj.toJSONString());
	 Response resp = req.post("http://49.249.28.218:8091/addProject");
	 resp.then().log().all();
	 resp.then().assertThat().statusCode(201);
	
	}
	
	@Test
	public void postDataToServerUsingHashMap() {
		// Create a HashMap
		Map<String, Object> hashMapData = new HashMap<>();
		hashMapData.put("createdBy", "Aariz");
		hashMapData.put("projectName", "facebook_456");
		hashMapData.put("status", "Created");
		hashMapData.put("teamSize", 5);
		
		// POST request using HashMap
		RequestSpecification req = RestAssured.given();
		req.contentType(ContentType.JSON);
		req.body(hashMapData);
		
		Response resp = req.post("http://49.249.28.218:8091/addProject");
		resp.then().log().all();
		resp.then().assertThat().statusCode(201);
	}

}