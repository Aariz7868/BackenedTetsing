package encryption;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
public class API_EncodeTest {
	
	@Test
	public void sampleTest() {
		given()
		.auth().preemptive().basic("rmgyantra", "rmgy@9999")
		.log().all()
		.when()
		.get("http://49.249.28.218:8091/Projects")
		.then()
		.log().all();
	}

}
