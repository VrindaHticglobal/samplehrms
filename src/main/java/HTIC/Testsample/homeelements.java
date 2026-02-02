package HTIC.Testsample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class homeelements {

	
	
	WebDriver driver;
	public homeelements(WebDriver driver)
	{
	this.driver= driver;
	PageFactory.initElements(driver,this);
	
	
	}
	@FindBy(className="oe_topbar_name")
	WebElement checkuser;
	
	public String checkusername()
	
	{
		
	
	String loguser=checkuser.getText();
	return loguser;
	}
}
