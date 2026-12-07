package practise;

import org.testng.annotations.Test;

import com.backend.testing.A;

import static com.backend.testing.A.*;

public class Runner {
	
	@Test
	public  void runTest() {
		A a1 = new A();
		a1.a().b().c().d();
		
	}
}
