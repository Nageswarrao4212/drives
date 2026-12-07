package testngfiles;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotaionsDemo1 {
	/*1) Login   -- @BeforeMethod
	2) Search -- @Test
	3)Logout --  @AfterMethod
	4)Login
	5)Advanced search  --- @Test
	6)Logout
	*/
	@BeforeMethod
	void login() {
		System.out.println("Login to app");
	}
	@Test(priority=1)
	void search() {
		System.out.println("Search for product");
	}
	@Test(priority=2)
	void advancedSearch() {
		System.out.println("Advanced search for product");
	}
	@AfterMethod
   void logout() {
	   System.out.println("Logout from app");
   }
}
