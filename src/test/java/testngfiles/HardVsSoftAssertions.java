package testngfiles;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardVsSoftAssertions {
	@Test
    void testHardAssertions() {
		System.out.println("Test Hard assertions");
		System.out.println("Test Hard Assertions with multiple statements");
		Assert.assertEquals(123,345);
		System.out.println("Test Hard Assertions with proper validations");
		System.out.println("Test Hard Assertions with multiple statements after assertion statement");
    }
	@Test
	void testSoftAssertions() {
		System.out.println("Test Soft assertions");
		System.out.println("Test Soft assertions with multiple statements");
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(123,345);
		System.out.println("Test Soft  Assertions with proper validations");
		System.out.println("Test Soft Assertions with multiple statements after assertion statement");
		sa.assertAll();
	}
}
