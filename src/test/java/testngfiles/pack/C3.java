package testngfiles.pack;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class C3 {
	@Test
	void pqr() {
		System.out.println("pqr from C3 class");
	 }
	@AfterSuite
	void as() {
		System.out.println("This is After Suite method..");
	}
	@BeforeSuite
	void bs() {
		System.out.println("This is Before Suite method..");
	}
	

}
