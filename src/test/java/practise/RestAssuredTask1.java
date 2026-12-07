package practise;
import java.io.File;
import org.testng.annotations.Test;
import io.restassured.path.json.JsonPath;

public class RestAssuredTask1 {
	@Test
	public void sampleTest()
	{
File fileObj = new File("./task.json");
	/*	String request = "{\r\n"
				+ "\r\n"
				+ "\"dashboard\": {\r\n"
				+ "\r\n"
				+ "\"purchaseAmount\": 910,\r\n"
				+ "\r\n"
				+ "\"website\": \"rahulshettyacademy.com\"\r\n"
				+ "\r\n"
				+ "},\r\n"
				+ "\r\n"
				+ "\"courses\": [\r\n"
				+ "\r\n"
				+ "{\r\n"
				+ "\r\n"
				+ "\"title\": \"Selenium Python\",\r\n"
				+ "\r\n"
				+ "\"price\": 50,\r\n"
				+ "\r\n"
				+ "\"copies\": 6\r\n"
				+ "\r\n"
				+ "},\r\n"
				+ "\r\n"
				+ "{\r\n"
				+ "\r\n"
				+ "\"title\": \"Cypress\",\r\n"
				+ "\r\n"
				+ "\"price\": 40,\r\n"
				+ "\r\n"
				+ "\"copies\": 4\r\n"
				+ "\r\n"
				+ "},\r\n"
				+ "\r\n"
				+ "{\r\n"
				+ "\r\n"
				+ "\"title\": \"RPA\",\r\n"
				+ "\r\n"
				+ "\"price\": 45,\r\n"
				+ "\r\n"
				+ "\"copies\": 10\r\n"
				+ "\r\n"
				+ "}\r\n"
				+ "\r\n"
				+ "]\r\n"
				+ "\r\n"
				+ "}";*/
	   
		
     JsonPath path = new JsonPath(fileObj);
         
    		 
    		int courseSize = path.get("courses.size()");
    		
    		System.out.println(courseSize);
    		
    		int purchaseAmount = path.getInt("dashboard.purchaseAmount");
    		System.out.println(purchaseAmount);
    		
    		String firstCourseTitle = path.getString("courses[0].title");
    				System.out.println(firstCourseTitle);
    				for(int i=0; i<courseSize;i++) {
    				String courseTitles = path.getString("courses["+i+"].title");
    				int coursePrice = path.getInt("courses["+i+"].price");
    				System.out.println(courseTitles+"==>"+coursePrice);
    				
    				}
    				int courseCopy = path.getInt("courses[2].copies");
    				System.out.println("number of copies sold by RPA is==>"+courseCopy);
    				
    				int sum = 0;	
    		for(int j = 0; j<courseSize;j++) {
    			int coursePrice = path.getInt("courses["+j+"].price");
    			int courseCopies = path.getInt("courses["+j+"].copies");
    		    
    			sum = sum + (coursePrice * courseCopies);
    			
    			System.out.println(sum);
    		}	
    		if(purchaseAmount==sum) {
    			
    			System.out.println(purchaseAmount+"<==PurchaseAmount is equal To Sum==>"+sum);
    		}
	}
	}


