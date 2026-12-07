package testngfiles;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AnnotaionsDemo2 {
	/*1) Login --- @BeforeClass
	2) Search --- @Test
	3) Adv search   --- @Test
	4) Logout  -- -AfterClass
	*/
	@BeforeClass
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
	@AfterClass
	void logout() {
		System.out.println("Logout from the app");
	}
}
