package com.sample.crud.withBddTest;

import org.json.simple.JSONObject;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SmpleTestForUpdateTest {
	
	@Test
	public void updateDataToServer() {
		JSONObject jsonObj = new JSONObject();
		jsonObj.put("createdBy", "Aariz");
		jsonObj.put("projectName", "Instagram_123");
		jsonObj.put("status", "Created");
		jsonObj.put("teamSize", 0);
	given()
	.contentType(ContentType.JSON)
	.body(jsonObj.toJSONString())
	.when()
	.put("http://49.249.28.218:8091/project/NH_PROJ_1088")
	.then().log().all()
	.assertThat().statusCode(200);
	}

}
