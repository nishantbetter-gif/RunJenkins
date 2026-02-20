package POM;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class AccountOverViewPage {
	
	WebDriver driver;
	WebDriverWait mywait;
	
	public AccountOverViewPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//table[@id='accountTable']//thead//tr//th")
	List<WebElement> Heading;
	
	public void GetHeading()
	{
		for(WebElement el:Heading) {
			mywait=new WebDriverWait(driver,Duration.ofSeconds(5000));
			mywait.until(ExpectedConditions.visibilityOf(el));
			System.out.print(el.getText()+"|");
		}
	}
	
	@FindBy(xpath="//tbody//tr[1]//td")
	List<WebElement> TableRow;
	
	@FindBy(xpath="//tbody//tr")
	List<WebElement> TableColumn;
	
	public void GettingTableData() {
		
		for(int i=1;i<=TableColumn.size();i++)
		{
			for(int j=1;j<=TableRow.size();j++)
			{
				mywait=new WebDriverWait(driver,Duration.ofSeconds(3));
				WebElement res=mywait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//tbody//tr["+i+"]//td["+j+"]"))));
				System.out.print(res.getText()+"|");
			}
			System.out.println("\n");
		}
	}

}
