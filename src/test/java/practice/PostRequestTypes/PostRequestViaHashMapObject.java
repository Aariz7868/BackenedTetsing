package practice.PostRequestTypes;

import org.json.simple.JSONObject;


import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.util.HashMap;

public class PostRequestViaHashMapObject {
	@Test
	public void postDataToServer() {
		HashMap<String, Object>  mapObject = new HashMap();
		mapObject.put("createdBy", "aariz");
		mapObject.put("status", "Created");
		mapObject.put("teamSize", 0);
		mapObject.put("projectName", "Orange1");
		
		given()
		.contentType(ContentType.JSON)
		.body(mapObject)
		.when()
		.post("http://49.249.28.218:8091/addProject")
		.then()
		.assertThat().statusCode(201)
		.log().all();
	}

}
