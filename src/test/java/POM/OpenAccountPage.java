package POM;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OpenAccountPage {

	WebDriver driver;
	WebDriverWait mywait;
	
	public OpenAccountPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//select[@id='type']")
	WebElement AccountType;
	
	public void SelectOption(String Account) {
		Select sel=new Select(AccountType);
		List<WebElement> options=sel.getOptions();
		for(WebElement el:options) {
			if(el.getText().equals(Account)) {
				el.click();
			}
		}
		
	}
	
	@FindBy(xpath="//select[@id='fromAccountId']")
	WebElement AccountNum;
	
	public void SelectAccountNumber(){
		Select sel=new Select(AccountNum);
		sel.selectByIndex(0);
	}
	
	@FindBy(xpath="//input[@type='button']")
	WebElement CreateAccountBtn;
	
	public void ClickCreateAccount() {
		CreateAccountBtn.click();
	}
	
	@FindBy(id="newAccountId")
	WebElement NewAccountId;
	
	public String NewAccount() {
		mywait=new WebDriverWait(driver,Duration.ofSeconds(50));
		mywait.until(ExpectedConditions.visibilityOf(NewAccountId));
		 
		 return NewAccountId.getText();
	}
}
