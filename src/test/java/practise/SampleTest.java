package practise;

import org.testng.annotations.Test;


import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class SampleTest {
	
	@Test
	public void sampleGetReqTest() {
		
		//Response resp = RestAssured.get("https://jsonplaceholder.typicode.com/posts");
		//System.out.println(resp.prettyPrint());
		get("https://jsonplaceholder.typicode.com/posts").then().log().all();
	}

}
