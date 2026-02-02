package HTIC.Testsample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginelements {

	WebDriver driver;
	public loginelements(WebDriver driver)
	{
	this.driver= driver;
	PageFactory.initElements(driver,this);
	
	
	}
	@FindBy(id="login")
	WebElement loginfeild;
	@FindBy(id="password")
	WebElement passfeild;
	@FindBy(xpath="//button[@type='submit']")
	WebElement loginbtn;
	
	public void loginaction(String email,String password)
	
{
		loginfeild.sendKeys(email);
		passfeild.sendKeys(password);
		loginbtn.click();
}
}
