package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {
	ChromeDriver driver;
	
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	}
	@Test
	public void search() {
		WebElement twotabsearchtextbox =driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		twotabsearchtextbox.sendKeys("mobiles");
		
		WebElement navsearchsubmitbutton = driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));
		 navsearchsubmitbutton.click();
		
		
		
	}

}
