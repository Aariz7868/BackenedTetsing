package ddt;

import static io.restassured.RestAssured.given;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import file.utility.HRMExcelUtility;
import io.restassured.http.ContentType;
import pojoClass.Utility.ProjectPojo;

public class AddMultipleProjectUsingExcelAndPojo {
	
	@Test(dataProvider="getData")
	public void sampleTest(String pName, String status) {
		ProjectPojo pObj= new ProjectPojo(pName, status, "Aariz", 0);
		
		given()
		.contentType(ContentType.JSON)
		.body(pObj)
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
