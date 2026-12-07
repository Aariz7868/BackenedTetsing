package ddt;

import org.testng.annotations.DataProvider;

import org.testng.annotations.Test;

import file.utility.HRMExcelUtility;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
public class AddMultipleProjectTest {
	
	@Test(dataProvider="getData")
	public void sampleTest(String pName, String status) {
		
		String reqBody = "{\r\n"
				+ "  \"createdBy\": \"Aariz\",\r\n"
				+ "  \"projectName\": \""+pName+"\",\r\n"
				+ "  \"status\": \""+status+"\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}";
		given()
		.contentType(ContentType.JSON)
		.body(reqBody)
		.when()
		.post("http://49.249.28.218:8091/addProject")
		.then().log().all();
		
	}
	@DataProvider
	public Object[][] getData() throws Throwable {
		HRMExcelUtility eLib = new HRMExcelUtility();
		int count = eLib.getRowCount("Projectddt");
		Object[][] objArr = new Object[count][2];
		for(int i = 0; i<count; i++) {
			objArr[i][0] = eLib.getDataFromExcel("Projectddt", i+1, 0);
			objArr[i][1] = eLib.getDataFromExcel("Projectddt", i+1, 1);
			
		}
		
		
		return objArr;
		
	}

}
