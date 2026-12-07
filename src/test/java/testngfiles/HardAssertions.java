package testngfiles;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertions {
    @Test
	void Test() {
		Assert.assertEquals("xyz", "xyz");
		//Assert.assertEquals(123, 345);
    	//Assert.assertEquals("abc", 123);
    	//Assert.assertEquals(123, 123);
    	//Assert.assertNotEquals("abc","abc");
    	//Assert.assertNotEquals(123,345);    	
    	//Assert.assertTrue(false);    	
    	//Assert.assertTrue(true);
    	//Assert.assertTrue(1==2);
    	//Assert.assertTrue(1==1);
    	//Assert.fail();	
    	
	}
}
