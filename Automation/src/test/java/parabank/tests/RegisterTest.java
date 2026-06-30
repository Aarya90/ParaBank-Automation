package parabank.tests;

import org.testng.annotations.Test;

import parabank.base.BaseTest;
import parabank.pages.RegisterPage;

public class RegisterTest extends BaseTest {
	@Test
	public void verifyUserRegistration() {
		RegisterPage registerpage=new RegisterPage(dr);
		registerpage.clickRegisterLink();
		registerpage.fillRegistrationForm("Arya", "Madhu", "Belle331", "belle32");
		registerpage.clickRegistrationButton();
		System.out.print("Successfully Executed!");
	}

}
