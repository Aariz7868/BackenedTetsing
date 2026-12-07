package encryption;

import java.util.Base64;

import org.testng.annotations.Test;

public class EncodeAndDecodeTest {
	
	@Test
	public void sampleTest() {
		//String encodeData = new String(Base64.getEncoder().encode("ABC".getBytes()));
		//System.out.println(encodeData);
		
		String decodeData = new String(Base64.getDecoder().decode("cm1neWFudHJhOnJtZ3lAOTk5OQ==".getBytes()));
		System.out.println(decodeData);
		
	}

}
