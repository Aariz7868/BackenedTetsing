package practice.PostRequestTypes;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class PostRequestViaJsonObject {
	@Test
	public void postDataToServer() {
		JSONObject jsonObject = new JSONObject();
		jsonObject.put("createdBy", "aariz");
		jsonObject.put("status", "Created");
		jsonObject.put("teamSize", 0);
		jsonObject.put("projectName", "Orange");
		
		given()
		.contentType(ContentType.JSON)
		.body(jsonObject.toJSONString())
		.when()
		.post("http://49.249.28.218:8091/addProject")
		.then()
		.assertThat().statusCode(201)
		.log().all();
	}

}
