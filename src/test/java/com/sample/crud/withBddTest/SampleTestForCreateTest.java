package com.sample.crud.withBddTest;

import org.json.simple.JSONObject;




import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SampleTestForCreateTest {
	
	@Test
	public void postDataToServer() {
		JSONObject jsonObj = new JSONObject();
		jsonObj.put("createdBy", 345);
		jsonObj.put("projectName", "facebook_124");
		jsonObj.put("status", "Created");
		jsonObj.put("teamSize", 0);
	   
		given()
	.contentType(ContentType.JSON)
	.body(jsonObj.toJSONString())
	.when()
	.post("http://49.249.28.218:8091/addProject")
	.then().log().all()
	.assertThat().statusCode(201);
	
	}

}
