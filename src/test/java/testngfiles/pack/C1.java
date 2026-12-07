package testngfiles.pack;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class C1 {
   @Test
   void abc() {
	   System.out.println("abc from C1 class");
   }
   @BeforeTest
   void bt() {
	   System.out.println("bt from C1 class");
   }
}
