package practiseResponseValidation;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

public class VerifyData_ComplexJsonXpath {
	
	@Test
	public void sampleTest() {
		Response resp=	given()
		           .get("http://49.249.28.218:8091/projects-paginated");
	                resp.then()
		           .log().all();
	                
	              List<String> lst=  JsonPath.read(resp.asString(), ".content[*].projectName");
	              for(String data: lst)
	              System.out.println(data);
	                
	               /* resp.then().assertThat().body("numberOfElements", Matchers.greaterThanOrEqualTo(20));
	                resp.then().assertThat().body("pageable.sort.unsorted", Matchers.equalTo(true));
	                resp.then().assertThat().body("content[0].projectId", Matchers.equalTo("NH_PROJ_3301"));
	               */ 
	}

}
