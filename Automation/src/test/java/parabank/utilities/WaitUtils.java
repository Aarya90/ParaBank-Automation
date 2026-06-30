package parabank.utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {
  public static void waitForElement(WebDriver dr,WebElement element) {
	  WebDriverWait wait=new WebDriverWait(dr, Duration.ofSeconds(10));
	  wait.until(ExpectedConditions.visibilityOf(element));
  }
}
