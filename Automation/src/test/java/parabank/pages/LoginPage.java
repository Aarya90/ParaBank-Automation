package parabank.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	WebDriver dr;
	WebDriverWait wait;
    private By userName=By.xpath("//input[@name='username']");
    private By password=By.xpath("//input[@name='password']");
    private By loginButton=By.xpath("//input[@type='submit']");
    
    public LoginPage(WebDriver dr) {
    	this.dr=dr;
    	this.wait=new WebDriverWait(dr,Duration.ofSeconds(10));
    	}

	public void UserLogin(String user, String pass) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(userName)).clear();
        dr.findElement(userName).sendKeys(user);
        dr.findElement(password).clear();
        dr.findElement(password).sendKeys(pass);		
	}
	public void clickLogin() {
		wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();	}
	

}
