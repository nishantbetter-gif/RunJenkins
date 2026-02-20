package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver){
		
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//input[@class='input'][@name='username']")
	WebElement Username;
	
	public void SendUserName(String username) {
		Username.sendKeys(username);
	}
	
	@FindBy(xpath="//input[@class='input'][@name='password']")
	WebElement Password;
	
	public void SendPassword(String password) {
		Password.sendKeys(password);
		
	}
	
	@FindBy(xpath="//input[@class='button']")
	WebElement LoginBtn;
	
	public void LoginClick() {
		LoginBtn.click();	
	}

}
