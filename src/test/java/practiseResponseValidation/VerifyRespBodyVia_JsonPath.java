package practiseResponseValidation;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.List;

public class VerifyRespBodyVia_JsonPath {
	@Test
	public void verifyResponseBodyVia_JsonPath() {
	Response resp=	given()
		           .get("http://49.249.29.5:8091/projects-paginated");
	                resp.then()
		           .log().all();
	                
	                resp.then().assertThat().body("numberOfElements", Matchers.greaterThanOrEqualTo(20));
	                resp.then().assertThat().body("pageable.sort.unsorted", Matchers.equalTo(true));
	                resp.then().assertThat().body("content[0].projectId", Matchers.equalTo("NH_PROJ_3301"));
	                
	               List<String> lst=resp.jsonPath().get("content.projectName");
	               System.out.println(lst);
	              /* int data= resp.jsonPath().get("numberOfElements");
	               System.out.println(data);
	             boolean data1=  resp.jsonPath().get("pageable.sort.unsorted");
	             System.out.println(data1);
	            String data3= resp.jsonPath().get("content[0].projectId");
	            System.out.println(data3);*/
	}

}
