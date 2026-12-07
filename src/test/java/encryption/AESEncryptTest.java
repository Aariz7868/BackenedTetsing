package encryption;

import javax.crypto.NoSuchPaddingException;

import org.testng.annotations.Test;

public class AESEncryptTest {

	@Test
	public void samplTest() throws Exception, Exception {
	String privateKey = "Ac03tEam@j!tu_#1";
	String data = "{\"name\" : \"Deepak\", \"id\" : \"tp-1\"}";
	
	EncryptAndDecryptUtility ed = new EncryptAndDecryptUtility();
	//System.out.println(ed.encrypt(data, privateKey));
	
	System.out.println(ed.decrypt("ZBN+Gs5UG517TaB2FisJuJQsVDwiJjqgRTkKPvxrN7nlFkElhfJqe0gQWVrWQkqU", privateKey));
}
}