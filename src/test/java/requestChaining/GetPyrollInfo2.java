package requestChaining;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class GetPyrollInfo2 {
	@Test
	public void sampleTest() {
		
		given()
		.formParam("client_id", "ninza-client")
		.formParam("client_secret", "gPQBf1Yxew5OMccMhzos1GefIyiSnXzM")
		.formParam("grant_type", "client_credentials")
		.post("http://49.249.28.218:8091/auth/realms/ninza/protocol/openid-connect/token")
		.then().log().all();
		
		//given()
		//.get("http://49.249.28.218:8091/admin/payrolls")
		//.then().log().all();
		
		
	}

}
