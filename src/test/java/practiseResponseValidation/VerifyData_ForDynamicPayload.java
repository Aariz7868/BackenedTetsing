package practiseResponseValidation;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

public class VerifyData_ForDynamicPayload {
	
	@Test
	public void sampleTest() {
		Response resp=	given()
		           .get("http://49.249.28.218:8091/projects-paginated");
	                resp.then()
		           .log().all();
	                
	              List<String> lst=  JsonPath.read(resp.asString(), "content[*].[?(@.projectName=='Airtel_3937')].projectId");
	              String actProjectId=lst.get(0);
	              Assert.assertEquals(actProjectId, "NH_PROJ_013");
	             // System.out.println(actProjectId);
	                
	                
	}

}
