package panCardMock;

import org.mockito.Mockito;

import org.testng.Assert;

class PANCard{
	public  String isValid(String panCard) {
		if(panCard.matches("[A-Z]{5}[0-9]{4}[A-Z]")==true) {
			return "is valid pan";
		}else {
			return "is invalid pan";
		}
	}


public static PANCard getMockObject() {
	PANCard mocObj = Mockito.mock(PANCard.class);
	 Mockito.when(mocObj.isValid("ABCDE1234A")).thenReturn("valid PAN card");
	 Mockito.when(mocObj.isValid("ABCDE1234B")).thenReturn("valid PAN card");
	 Mockito.when(mocObj.isValid("ABCDE1234C")).thenReturn("invalid PAN card");
	return mocObj;
}
}
public class MockingTest {
	public static void main(String[] args) {
		PANCard obj = PANCard.getMockObject();
		Assert.assertEquals(obj.isValid("ABCDE1234D"), "valid PAN card");
		
		
	}

}
