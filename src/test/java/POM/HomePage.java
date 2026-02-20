package POM;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//h1[@class='title'][normalize-space()='Accounts Overview']")
	WebElement AccoutOverview;
	
	public String IsPresent() {
		return AccoutOverview.getText();
	}
	
	@FindBy(xpath="//a[normalize-space()='Accounts Overview']")
	WebElement AccOverLink;
	
	public void AccOverClick() {
		AccOverLink.click();
	}
	
	@FindBy(linkText="Open New Account")
	WebElement OpenAccount;
	
	public void OpenAccountClick() {
		OpenAccount.click();
	}
	
	
	

}
