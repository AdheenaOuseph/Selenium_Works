package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google {
	ChromeDriver driver;
	
	@Before
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
	}
	@Test
	public void search() {
		WebElement gLFyf=driver.findElement(By.className("gLFyf"));
		gLFyf.sendKeys("mobiles");
		
		WebElement search=driver.findElement(By.id("APjFqb"));
		search.sendKeys(Keys.ENTER);    //entering values in search field
		
		
		
	}

}
