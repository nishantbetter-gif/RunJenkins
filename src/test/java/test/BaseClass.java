package test;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;



public class BaseClass {
	
	public WebDriver driver;
	public Logger logger; // Logg
	public Properties proper;
	
	@BeforeMethod
	public void OpenBrowser() throws IOException{
		
		
		//loading config files
		FileReader fr=new FileReader("./src//test//resources//config.properties");
		proper=new Properties();
		proper.load(fr);
		
		//logger file
		logger =LogManager.getLogger(this.getClass());
		
		driver=new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.get(proper.getProperty("url"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));	
	}
	
	@AfterMethod
	public void CloseBrowser() {
		
		driver.quit();
		
	}
	
	
}
