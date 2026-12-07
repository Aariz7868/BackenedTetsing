package practice.PostRequestTypes;

import org.json.simple.JSONObject;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojoClass.Utility.ProjectPojo;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.Random;

public class PostRequestViaPojoClassTest {
	@Test
	public void postDataToServer() {
		//create an object to pojo class
		Random random = new Random();
		int ranNum = random.nextInt(5000);
		
		ProjectPojo pObj = new ProjectPojo("Orange_"+ranNum, "Created", "Aariz", 0);
		
		
		given()
		.contentType(ContentType.JSON)
		.body(pObj)
		.when()
		.post("http://49.249.28.218:8091/addProject")
		.then()
		.assertThat().statusCode(201)
		.log().all();
	}

}
