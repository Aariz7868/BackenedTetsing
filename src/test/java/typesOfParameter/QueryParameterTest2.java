package typesOfParameter;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;


public class QueryParameterTest2 {
	@Test
	public void sampleTest() {
		
		given()
		.queryParam("teamSize", 0)
		.when()
		.get("http://49.249.28.218:8091/project")
		.then()
		.log().all();
		
	}

}
