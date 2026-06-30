package parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
	WebDriver dr;
	private By registerLink=By.linkText("Register");
	private By firstnameField=By.id("customer.firstName");
	private By lastnameField=By.id("customer.lastName");
    private By addressField=By.id("customer.address.street");
    private By cityField=By.id("customer.address.city");
    private By stateField=By.id("customer.address.state");
    private By zipcodeField=By.id("customer.address.zipCode");
    private By phoneField=By.id("customer.phoneNumber");
    private By ssnField=By.id("customer.ssn");
    
    private By usernameField=By.id("customer.username");
    private By passwordField=By.id("customer.password");
    private By confirmField=By.id("repeatedPassword");
    private By registerButton=By.xpath("//input[@type='submit']");
    
    public RegisterPage(WebDriver dr) {
    	this.dr=dr;
    }
    public void clickRegisterLink() {
    	dr.findElement(registerLink).click();
    }
    public void fillRegistrationForm(String firstName, String lastName,String userName,String password) {
    	dr.findElement(firstnameField).sendKeys(firstName);
    	dr.findElement(lastnameField).sendKeys(lastName);
    	
    	dr.findElement(addressField).sendKeys("Kalkaji");
    	dr.findElement(cityField).sendKeys("New Delhi");
    	dr.findElement(stateField).sendKeys("Delhi");
    	dr.findElement(zipcodeField).sendKeys("110019");
    	dr.findElement(phoneField).sendKeys("011-2277444");
    	dr.findElement(ssnField).sendKeys("123456789");
    	
    	dr.findElement(usernameField).sendKeys(userName);
    	dr.findElement(passwordField).sendKeys(password);
    	dr.findElement(confirmField).sendKeys(password);
    }
    public void clickRegistrationButton() {
    	dr.findElement(registerButton).click();
    }
    
}
