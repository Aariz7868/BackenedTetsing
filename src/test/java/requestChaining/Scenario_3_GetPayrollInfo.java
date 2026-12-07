package requestChaining;
import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class Scenario_3_GetPayrollInfo {
	
	@Test
	public void sampleTest() {
		
		//Api-1 get Auth API-1
		Response resp =given()
		.formParam("client_id", "ninza-client")
		.formParam("client_secret", "gPQBf1Yxew50MccMhzos1GefIyiSnXzM")
		.formParam("grant_type", "client_credentials")
		.when()
		.post("http://49.249.28.218:8180/auth/realms/ninza/protocol/openid-connect/token");
		resp.then()
		.log().all();
		
		//capture the token from the response 
		String token =resp.jsonPath().get("access_token");
		
		//Api-2 get payroll info
		given()
		.auth().oauth2(token)
		.get("http://49.249.28.218:8091//admin/payrolls")
		.then()
		.log().all();
	}

}
