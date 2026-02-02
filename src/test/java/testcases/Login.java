package testcases;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.HasFullPageScreenshot;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import HTIC.Testsample.Baseclass;
import HTIC.Testsample.homeelements;
import HTIC.Testsample.loginelements;

public class Login extends Baseclass{
	
	@Test
	public void logincheck() throws InterruptedException
	{

		loginelements logaction=new loginelements(driver);
		logaction.loginaction("vrinda@hticglobal.com", "123");
		homeelements home=new homeelements(driver);
		Thread.sleep(3000);
		String namecheck=home.checkusername();
		Assert.assertEquals("vrinda", namecheck);
				

	
	}
	
	
	
		
		
	
	
}




		

