package schemaValidation;

import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import static io.restassured.module.jsv.JsonSchemaValidator.*;

import java.io.File;

import static io.restassured.RestAssured.*;
public class ValidateSchema {
	
	@Test
	public void schemaValidation() {
		File file = new File("src/test/resources/projectSchema.json");
	Response resp=	given()
			.when()
		.get("http://49.249.29.4:8091/projects");
	//resp.then().log().all();
		resp.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(file));
	}

}
