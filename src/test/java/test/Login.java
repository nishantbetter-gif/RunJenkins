package test;





import org.testng.Assert;
import org.testng.annotations.Test;

import POM.HomePage;
import POM.LoginPage;


public class Login extends BaseClass {

@Test
public void LoginTest() throws InterruptedException {
	
	try {
	logger.info("Starting TestCase");
		
		LoginPage lp=new LoginPage(driver);
		lp.SendUserName(proper.getProperty("username"));
		lp.SendPassword(proper.getProperty("password"));
		lp.LoginClick();
	
		HomePage hp=new HomePage(driver);
		Assert.assertEquals(hp.IsPresent(),"Accounts Overview");
		
		Thread.sleep(4000);
		
		logger.info("Ending TestCase");
		

}
catch(Exception e) {
	logger.info("Failed");
	logger.trace("Info");
	Assert.fail();
}
	
}
	
}
