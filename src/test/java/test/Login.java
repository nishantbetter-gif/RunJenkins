package test;




import org.testng.Assert;
import org.testng.annotations.Test;

import POM.HomePage;
import POM.LoginPage;


public class Login extends BaseClass {

@Test
public void LoginTest() throws InterruptedException {
		
		LoginPage lp=new LoginPage(driver);
		lp.SendUserName("nishant2296");
		lp.SendPassword("Nishant@2207");
		lp.LoginClick();
	
		HomePage hp=new HomePage(driver);
		Assert.assertEquals(hp.IsPresent(),"Accounts Overview");
		
		Thread.sleep(4000);
		
	}
	
	
}
