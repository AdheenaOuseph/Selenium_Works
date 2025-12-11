package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathprgm {
	ChromeDriver driver;
	
	
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login() {
		WebElement email=driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys("adh@gmail.com");
		
		WebElement pass=driver.findElement(By.xpath("//input[@id='pass']"));
		pass.sendKeys("adh123");
		
		WebElement loginbtn=driver.findElement(By.xpath("//button[@name='login']"));
		loginbtn.click();
	}

	

}
