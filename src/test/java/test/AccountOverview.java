package test;



import org.testng.annotations.Test;

import POM.AccountOverViewPage;
import POM.HomePage;
import POM.LoginPage;

public class AccountOverview  extends BaseClass{
	
	@Test
	public void AccountOverViewTest() {
		LoginPage lp=new LoginPage(driver);
		lp.SendUserName("nishant2296");
		lp.SendPassword("Nishant@2207");
		lp.LoginClick();
		
		HomePage hp=new HomePage(driver);
		hp.AccOverClick();
		
		AccountOverViewPage acc=new AccountOverViewPage(driver);
		acc.GetHeading();
		System.out.println("\n");
		acc.GettingTableData();
		
		
	}

}
