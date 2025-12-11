package testngpkg;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class Datadriventest {
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	@Test
	public void login() {
		WebElement user=driver.findElement(By.xpath("//*[@id=\"username\"]"));
		user.sendKeys("student");
		
		WebElement pass=driver.findElement(By.xpath("//*[@id=\"password\"]"));
		pass.sendKeys("Password123");
		WebElement submit = driver.findElement(By.xpath("//*[@id=\"submit\"]"));
		submit.click();
		
		String expeurl="https://practicetestautomation.com/logged-in-successfully/";
		String actualurl=driver.getCurrentUrl()	;
		
		//if(expeurl.equals(actualurl)) 
		//{
		//	System.out.println("login success");
		//}
		//else
		//{
		//	System.out.println("login failed");
		//}
		
		Assert.assertEquals(expeurl, actualurl);
		System.out.println("login failed");
		
		
		
		
		
	}
}
