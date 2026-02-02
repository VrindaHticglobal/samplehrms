package HTIC.Testsample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;



public class Baseclass {
	public WebDriver driver;
	
	
	public void initialisebrowser() {
		

	 driver = new ChromeDriver();	
	

}
	@BeforeClass
	public void launchapp()
	{
		
		initialisebrowser();
		driver.get("https://beta.hticglobal.com/web/login");
		
	}
}