package test;



import org.testng.Assert;
import org.testng.annotations.Test;

import POM.AccountOverViewPage;
import POM.HomePage;
import POM.LoginPage;

public class AccountOverview  extends BaseClass{
	
	@Test
	public void AccountOverViewTest() {
		
		try {
		logger.info("Starting TestCase");
		LoginPage lp=new LoginPage(driver);
		lp.SendUserName(proper.getProperty("username"));
		lp.SendPassword(proper.getProperty("password"));
		lp.LoginClick();
		
		HomePage hp=new HomePage(driver);
		hp.AccOverClick();
		
		AccountOverViewPage acc=new AccountOverViewPage(driver);
		acc.GetHeading();
		System.out.println("\n");
		acc.GettingTableData();
		logger.info("Ending TestCase");
		
	}
		
		catch(Exception e) {
			logger.info("Failed");
			logger.trace("Logs");
			Assert.fail();
			}
		}

}
