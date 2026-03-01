package POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TransferPage {
	
	WebDriver driver;
	WebDriverWait mywait;
	
	public TransferPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}

	@FindBy(id="amount")
	WebElement AmountBox;
	
	public void SendAmount(String amount) {
		AmountBox.sendKeys(amount);
	}
	
	@FindBy(xpath="//select[@id='fromAccountId']")
	WebElement FromAccountTable;
	
	public void SelectFromAcount() {
		
		Select sel=new Select(FromAccountTable);
		sel.selectByIndex(0);
	}
	
	@FindBy(xpath="//select[@id='toAccountId']")
	WebElement ToAccountTable;
	
	public void SelectToAcount() {
		
		Select sel=new Select(ToAccountTable);
		sel.selectByIndex(1);
	}
	
	@FindBy(xpath="//input[@type='submit']")
	WebElement TransferBtn;
	
	public void TransferClick() {
		TransferBtn.click();
	}
	
	@FindBy(xpath="//div//p//span[@id='amountResult']")
	WebElement AmountVerification;
	
	public String GetAmount() {
		mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
		mywait.until(ExpectedConditions.visibilityOf(AmountVerification));
		return AmountVerification.getText();
	}
	
}
