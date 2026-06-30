package parabank.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import parabank.base.BaseTest;
import parabank.pages.LoginPage;
import parabank.pages.TransferFunds;

public class TransferFundTest extends BaseTest{
@Test
public void verifyTransfer() {
	WebDriverWait localWait = new WebDriverWait(dr, Duration.ofSeconds(10));
	LoginPage login=new LoginPage(dr);
	login.UserLogin("john","demo");
	login.clickLogin();
	System.out.println("Current URL after login attempt: " + dr.getCurrentUrl());
	localWait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Log Out")));
	TransferFunds transfer=new TransferFunds(dr);
	//System.out.println(dr.getCurrentUrl());
	transfer.clickTransfer();
	
	transfer.transferAmt(100.00);
	transfer.selectTransfer();
	transfer.clickTransferButton();
	System.out.println("Fund transferred successfully");
	
}

}
