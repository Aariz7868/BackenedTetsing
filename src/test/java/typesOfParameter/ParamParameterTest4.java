package typesOfParameter;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;


public class ParamParameterTest4 {
	@Test
	public void sampleTest() {
		
		given()
		.formParam("projectId", "NH_PROJ_1172")
		.log().all()
		.when()
		.post("http://49.249.28.218:8091/project")
		.then()
		.log().all();
		
	}

}
