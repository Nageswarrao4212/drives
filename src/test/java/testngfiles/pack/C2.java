package testngfiles.pack;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class C2 {
	@Test
     void xyz() {
    	 System.out.println("xyz from C2 class");
     }
	@AfterTest
	void at() {
		System.out.println("at from C2 class");
	}
	
}
