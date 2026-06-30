package parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class OpenNewAccount {
	WebDriver dr;
	private By openNewAccount=By.linkText("Open New Account");
	private By accountTypeDropdown=By.id("type");
	//private By fromAccountDropdown=By.id("fromAccountId");
	private By openAccountBtn=By.xpath("//input[@type='button']");

public OpenNewAccount(WebDriver dr) {
	this.dr=dr;
	}
public void clickOpenNewAccount() {
	dr.findElement(openNewAccount).click();
}
public void openAccountType(String savings) {
	Select selectType=new Select(dr.findElement(accountTypeDropdown));
	selectType.selectByVisibleText(savings);
}
public void clickOpenAccount() {
	dr.findElement(openAccountBtn).click();	
}
}
