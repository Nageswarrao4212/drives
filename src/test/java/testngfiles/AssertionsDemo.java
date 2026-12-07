package testngfiles;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionsDemo {
@Test
 void testTitle() {
	 String exp_title="OpenCart";
	 String act_title="ShopCart";
	/* if(exp_title.equals(act_title)){
		 System.out.println("Test Passed");
	 }
	 else {
		 System.out.println("Test Failed");
	 }*/
		// Assert.assertEquals(exp_title, act_title);
	 if(exp_title.equals(act_title)) {
		 System.out.println("Test Passed");
		 Assert.assertTrue(true);
	 }
	 else {
		 System.out.println("Test Failed");
		 Assert.assertTrue(false);
	 }
	 }

}
