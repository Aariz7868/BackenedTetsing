package com.sample.crud.withBddTest;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class SampleTestForPartialUpdateTest {
	
	@Test
	public void partialUpdateDataToServer() {
		JSONObject jsonObj = new JSONObject();
		
		jsonObj.put("projectName", "Apple_456");
		given()
		.contentType(ContentType.JSON)
		.body(jsonObj.toJSONString())
		.when()
		.patch("http://49.249.28.218:8091/project/NH_PROJ_1088")
		.then()
		.assertThat().statusCode(200)
		.log().all();
		
	}

}
