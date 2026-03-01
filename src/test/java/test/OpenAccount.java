package test;

import org.testng.annotations.Test;

import POM.HomePage;
import POM.LoginPage;
import POM.OpenAccountPage;

public class OpenAccount extends BaseClass {
	
	@Test
	public void OpenAccountTest() throws InterruptedException {
		logger.info("Starting TestCase");
	
		LoginPage lp=new LoginPage(driver);
		lp.SendUserName(proper.getProperty("username"));
		lp.SendPassword(proper.getProperty("password"));
		lp.LoginClick();
		
		HomePage hp=new HomePage(driver);
		hp.OpenAccountClick();
		
		OpenAccountPage accpage=new OpenAccountPage(driver);
		accpage.SelectOption("SAVINGS");
		accpage.SelectAccountNumber();
		accpage.ClickCreateAccount();
		System.out.println(accpage.NewAccount());
		logger.info("Ending TestCase");
		
//		Thread.sleep(3000);
		
		
	}

}
