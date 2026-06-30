package parabank.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
protected WebDriver dr;
protected WebDriverWait wait;
@BeforeMethod
public void setUp() {
	dr=new ChromeDriver();
	wait=new WebDriverWait(dr,Duration.ofSeconds(10));
	dr.manage().window().maximize();
	dr.get("https://parabank.parasoft.com/parabank/index.htm");
}
@AfterMethod
public void tearDown() {
	if(dr!=null) {
		dr.quit();
	}
	
}
}
