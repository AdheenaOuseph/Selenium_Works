package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Paramspgm3 
{
	ChromeDriver driver;
	
	@BeforeTest
	
	public void setup() 
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	@Test
	public void login() throws InterruptedException
	{
		WebElement username=driver.findElement(By.id("ulogin"));
		username.sendKeys("adheena");
		
		Thread.sleep(3000);
		
		Actions act=new Actions(driver);
		act.keyDown(username,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL); 
		act.keyDown(username,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL); 
		
		WebElement pass=driver.findElement(By.id("upass"));
		act.keyDown(pass,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
		act.perform();
		
		Thread.sleep(2000);
		
		
	}
	@AfterTest
	public void teardown() 
	{
		driver.quit();
	}
		
		
	
	

}
