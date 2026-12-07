package typesOfParameter;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;


public class FormParameterTest3 {
	@Test
	public void sampleTest() {
		
		given()
		.param("projectId", "NH_PROJ_1172")
		.log().all()
		.when()
		.post("http://49.249.28.218:8091/project")
		.then()
		.log().all();
		
	}

}
