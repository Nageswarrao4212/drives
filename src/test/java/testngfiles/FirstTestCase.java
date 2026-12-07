package testngfiles;

import org.testng.annotations.Test;

public class FirstTestCase {
	/*
	 1) Open app
	 2) Login
	 3) Logout
	  
	 */

	@Test(priority=50)
	void Login() {
		System.out.println("Login");
	}
	@Test(priority=100)
	void Logout() {
		System.out.println("Logout from app");
	}
	@Test(priority=10)
	void openApp() {
		System.out.println("Open app");	
	 }
	
	
}
