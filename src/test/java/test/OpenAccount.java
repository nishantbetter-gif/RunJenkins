package test;

import org.testng.annotations.Test;

import POM.HomePage;
import POM.LoginPage;
import POM.OpenAccountPage;

public class OpenAccount extends BaseClass {
	
	@Test
	public void OpenAccountTest() throws InterruptedException {
	
		LoginPage lp=new LoginPage(driver);
		lp.SendUserName("nishant2296");
		lp.SendPassword("Nishant@2207");
		lp.LoginClick();
		
		HomePage hp=new HomePage(driver);
		hp.OpenAccountClick();
		
		OpenAccountPage accpage=new OpenAccountPage(driver);
		accpage.SelectOption("SAVINGS");
		accpage.SelectAccountNumber();
		accpage.ClickCreateAccount();
		System.out.println(accpage.NewAccount());
		
		
//		Thread.sleep(3000);
		
		
	}

}
