package testngfilesgrp;

import org.testng.annotations.Test;

public class SignUpTests {
	@Test(priority=1,groups= {"regression"})
    void signUpByEmail() {
    	System.out.println("SignUp By Email...");
    }
	@Test(priority=2,groups= {"regression"})
	void signUpByFaceBook() {
		System.out.println("SignUp By Facebook...");
	}
	@Test(priority=3,groups= {"regression"})
	void signUpByTwitter() {
		System.out.println("SignUp By Twitter...");
	}
}
