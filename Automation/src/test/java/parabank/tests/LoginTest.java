package parabank.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import parabank.base.BaseTest;
import parabank.pages.LoginPage;

public class LoginTest extends BaseTest{
	@DataProvider(name="loginData")
	public Object[][] loginData(){
		return new Object[][] {
						{"john","demo"}
			};
	}
	@DataProvider(name="invalidData")
	public Object[][] invalidData(){
		return new Object[][] {
			{"abc","abc1"}
		};
	}
  @Test(dataProvider="loginData")
  public void verifyLogin(String user, String pass) {
	  LoginPage loginpage=new LoginPage(dr);
	  loginpage.UserLogin(user,pass);
	  loginpage.clickLogin();
	  
	  System.out.println(dr.getTitle());
	    System.out.println(dr.getCurrentUrl());
	  Assert.assertTrue(dr.getPageSource().contains("Accounts Overview"));
	  System.out.println("Successfully Logged in");
  }
  @Test(dataProvider="invalidData")
		  public void verifyInvalidLogin(String user, String pass) {
	      LoginPage loginpage=new LoginPage(dr);
	      loginpage.UserLogin(user, pass);
	      loginpage.clickLogin();
	      System.out.println(dr.getTitle());
	      System.out.println(dr.getCurrentUrl());
	      Assert.assertTrue(dr.getCurrentUrl().contains("login.htm"));
		  System.out.println("Invalid Login verified");

  }

}
