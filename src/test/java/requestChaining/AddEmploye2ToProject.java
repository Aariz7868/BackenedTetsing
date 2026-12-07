package requestChaining;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoClass.Utility.EmployeePOJO;
import pojoClass.Utility.ProjectPojo;

import static io.restassured.RestAssured.*;

import java.util.Random;

public class AddEmploye2ToProject {
	@Test
	public void sampleTest() {
		Random ran = new Random();
		int random=ran.nextInt(10000);
		ProjectPojo pobj=new ProjectPojo("kkr"+random, "created", "Aariz", 0);
	Response resp=	given()
		.contentType(ContentType.JSON)
		.body(pobj)
		.when()
		.post("http://49.249.28.218:8091/addProject");
		 resp.then()
		 .assertThat()
		 .body("msg", Matchers.equalTo("Successfully Added")).log().all();
		 String projName=resp.jsonPath().getString("projectName");
		 
		 //API- add employe to project
		 
		 EmployeePOJO empObj= new EmployeePOJO("Architect", "07/06/1996", "mohdaariz997@gmail.com", "user_"+random, 15, "9765435665", projName, "ROLE_EMPLOYEE", "user_"+random );
		 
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
