package requestChaining;
import static io.restassured.RestAssured.given;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Random;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateOrderWithNimbblPayment {
	public static void main(String[] args) {
		
		//https://nimbbl.biz/docs/api-reference/introduction/
		
		//set base uri
		//baseURI="https://api.nimbbl.tech/";
		System.out.println("*********Authorization Post Request*********");
		//Authhorization POST request to generate token
		String accessKey = "access_key_pkshdhhhGG2";
		String accessSecret = "access_key_pkshdgjajhhhGG2";
		
		String authorizationRequestBody = "{\"access_key\":\""+accessKey+"\",\"acess_secret\":\""+accessSecret+"\"}";
		Response authorizationResponseBody = given()
				.body(authorizationRequestBody)
				.contentType(ContentType.JSON)
				.post("");
		authorizationResponseBody.then().log().all();
		
		String bearerToken= authorizationResponseBody.jsonPath().get("token");
		
		System.out.println("*********Create an order Post Request*********");
		//create an order POST Request
		String invoiceId = "Inv_"+new Random().nextInt();
		String createOrderRequestBody = "{\"access_key\":\""+invoiceId+"\",\"acess_secret\":\"amount\"}";
		Response createOrderResponseBody = given()
				.header("Authorization", "Bearer "+bearerToken)
				.body(createOrderRequestBody)
				.contentType(ContentType.JSON)
				.post("");
		createOrderResponseBody.then().log().all();
		String orderId= createOrderResponseBody.jsonPath().get("order_id");
		String userToken= createOrderResponseBody.jsonPath().get("user.token");
		
		System.out.println("*********Initiate Post Request*********");
		//Initiate payment POST Request
		LinkedHashMap<String, String> initiatePaymentHeader = new LinkedHashMap<>();
		initiatePaymentHeader.put( "Authorization", "Bearer "+bearerToken);
		initiatePaymentHeader.put("x-nimbbl-user-token", userToken);
		
		String initiatePaymentRequestBody = "{\"access_key\":\""+orderId+"\",\"acess_secret\":\"amount\"}";
		Response initiatePaymentResponseBody = given()
				.header("Authorization", "Bearer "+bearerToken)
				.body(createOrderRequestBody)
				.contentType(ContentType.JSON)
				.post("");
		initiatePaymentResponseBody.then().log().all();
		String redirectUrl= initiatePaymentResponseBody.jsonPath().get("next[0].url");
		String transactionId= initiatePaymentResponseBody.jsonPath().get("transaction_id");
		
		System.out.println("************webhook payment confirmation************");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(redirectUrl);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.findElement(By.id("username")).sendKeys("payu");
		driver.findElement(By.id("password")).sendKeys("payu");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		driver.findElement(By.id("//input[@type='submit']")).click();
		
		System.out.println("************Transaction enquiry POST Request************");
		
		LinkedHashMap<String, String> transactionEnquiryHeader = new LinkedHashMap<>();
		transactionEnquiryHeader.put( "Authorization", "Bearer "+bearerToken);
		transactionEnquiryHeader.put("x-nimbbl-user-token", userToken);
		
		String transactionEnquiryRequestBody = "{\"access_key\":\""+transactionId+"\",\"acess_secret\":\"amount\"}";
		Response transactionEnquiryResponseBody = given()
				.headers(transactionEnquiryHeader)
				.body(transactionEnquiryRequestBody)
				.contentType(ContentType.JSON)
				.when()
				.post("");
		transactionEnquiryResponseBody.then().log().all();
		
		String orderStatus= transactionEnquiryResponseBody.jsonPath().get("order.status");
		
		
				
	}

}
