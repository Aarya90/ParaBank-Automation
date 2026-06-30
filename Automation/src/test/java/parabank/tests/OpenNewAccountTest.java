package parabank.tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import parabank.base.BaseTest;
import parabank.pages.LoginPage;
import parabank.pages.OpenNewAccount;

public class OpenNewAccountTest extends BaseTest{
	@Test
	public void verifyOpenSavingsAccount()throws InterruptedException{
		LoginPage loginpage=new LoginPage(dr);
		loginpage.UserLogin("john","demo");
		loginpage.clickLogin();

	WebDriverWait wait=new WebDriverWait(dr,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("overview"));
	    Assert.assertTrue(
			   dr.getCurrentUrl().contains("overview"),"Login Failed");
	           System.out.println(dr.getCurrentUrl());
				System.out.println(dr.getTitle());
				OpenNewAccount open=new OpenNewAccount(dr);
				open.clickOpenNewAccount();
				open.openAccountType("SAVINGS");
				open.clickOpenAccount();
				Assert.assertTrue(
						dr.getPageSource().contains("Congratulations"),"Account creation failed");
				
				System.out.println("Account is successfully created");
	}
	
	

}
