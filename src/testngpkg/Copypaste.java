package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Copypaste 
{
	ChromeDriver driver;
	
	
	@BeforeTest
	public void setup() 
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
	@Test
	public void login() throws InterruptedException
	{
		WebElement fullname=driver.findElement(By.xpath("//input[contains(@name,'name')]"));
		fullname.sendKeys("Abcd");
		
		Thread.sleep(3000);
		
		//copy value from full name field
		
		Actions act=new Actions(driver);
		act.keyDown(fullname,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);  //presses the CTRL key
		
		act.keyDown(fullname,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);    //CTRL+c
		
		
		WebElement mail=driver.findElement(By.xpath("//input[contains(@name,'login')]"));
		act.keyDown(mail,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);    //CTRL+v
		act.perform();
		
	}
	@AfterTest
	public void teardown() 
	{
		driver.quit();
	}

}
