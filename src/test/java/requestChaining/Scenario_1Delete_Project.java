package requestChaining;

import org.hamcrest.Matchers;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoClass.Utility.ProjectPojo;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.Random;

public class Scenario_1Delete_Project {
	@Test
	public void postDataToServer() {
		//create an object to pojo class
		Random random = new Random();
		int ranNum = random.nextInt(5000);
		
		//Api-1==>add a project inside server
		ProjectPojo pObj = new ProjectPojo("Airtel_"+ranNum, "Created", "Aariz", 0);
		
		
	Response resp =	given()
		.contentType(ContentType.JSON)
		.body(pObj)
		.when()
		.post("http://49.249.28.218:8091/addProject");
		resp.then()
		.assertThat().statusCode(201)
		.and()
		.assertThat().body("msg", Matchers.equalTo("Successfully Added"))
		.log().all();
		
		//capture project name from the response
		String projectId = resp.jsonPath().getString("projectId");
		System.out.println(projectId);
		
		//Api-2==> delete project
		given()
		.delete("http://49.249.28.218:8091/project/"+projectId)
		.then().log().all();
	}

}
