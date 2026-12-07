package requestChaining;

import static io.restassured.RestAssured.given;

import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoClass.Utility.EmployeePOJO;
import pojoClass.Utility.ProjectPojo;

public class Scenario_2_AddEmployToProject {

	@Test
	public void sampleTest() {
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
				String projName = resp.jsonPath().getString("projectName");
				System.out.println(projName);
				
				//Api-2==> add employee to same project
				
				EmployeePOJO empObj = new EmployeePOJO("Architect", "24/04/1996", "mohdaariz991@gmail.com", "user_"+ranNum, 18, "7890678989", projName, "ROLE_EMPLOYEE", "user_"+ranNum);
				given()
				.contentType(ContentType.JSON)
				.body(empObj)
				.when()
				.post("http://49.249.28.218:8091/employees")
				.then()
				.assertThat().statusCode(201)
				.log().all();
	}
}
