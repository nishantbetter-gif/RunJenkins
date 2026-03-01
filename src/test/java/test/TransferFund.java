package test;


import org.testng.Assert;
import org.testng.annotations.Test;

import POM.HomePage;
import POM.LoginPage;
import POM.TransferPage;

public class TransferFund extends BaseClass {
	
	
	@Test
	public void TransferFundTest() throws InterruptedException {
		try {
		logger.info("Starting TestCase");
		
		LoginPage lp=new LoginPage(driver);
		lp.SendUserName(proper.getProperty("username"));
		lp.SendPassword(proper.getProperty("password"));
		lp.LoginClick();
		
		HomePage hp=new HomePage(driver);
		hp.TransferFundClick();
		
		
		TransferPage tp=new TransferPage(driver);
		tp.SendAmount("100");
		tp.SelectFromAcount();
		tp.SelectToAcount();
		tp.TransferClick();
		
		
		String amount=tp.GetAmount();
		Assert.assertEquals(amount,"$100.00");
		logger.info("Ending TestCase");
		}
		
		catch(Exception e) {
			logger.error("Failed");
			logger.trace("logs");
			Assert.fail();
		}
		
		finally{
	  System.out.println("Test Case Executed");
		}
		
	}
	
	

}
