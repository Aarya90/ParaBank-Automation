package parabank.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TransferFunds {
	
    WebDriver dr;
    WebDriverWait wait;
    private By transferLink=By.linkText("Transfer Funds");
    private By amount=By.id("amount");
    private By fromAccountID=By.id("fromAccountId");
    private By toAccountID=By.id("toAccountId");
    private By transferBtn=By.xpath("//input[@type='submit']");
    
 public TransferFunds(WebDriver dr) {
	 this.dr=dr;
	 this.wait=new WebDriverWait(dr,Duration.ofSeconds(10));
 }
 public void clickTransfer() {
 	 wait.until(ExpectedConditions.elementToBeClickable(transferLink)).click();
}
 public void transferAmt(double amt) {
	 wait.until(ExpectedConditions.visibilityOfElementLocated(amount)).sendKeys(String.valueOf(amt));
 }
 
 
 public void selectTransfer() {
	 wait.until(ExpectedConditions.presenceOfNestedElementLocatedBy(fromAccountID, By.tagName("option")));	
	 Select from=new Select(dr.findElement(fromAccountID));
	 from.selectByIndex(0);
	 Select to=new Select(dr.findElement(toAccountID));
	 try {
         to.selectByIndex(1);
     } catch (Exception e) {
         to.selectByIndex(0); 
     } }
 
 public void clickTransferButton() {
	 dr.findElement(transferBtn).click();
 }
}
