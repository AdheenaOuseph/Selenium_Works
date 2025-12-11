package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon2 {
ChromeDriver driver;
	
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	}
	@Test
	public void cart() {
		driver.get("https://www.amazon.in/gp/bestsellers/?ref_=nav_cs_bestsellers");
		driver.manage().window().maximize();
		
		WebElement imageElement =driver.findElement(By.xpath("//img[@class='a-dynamic-image p13n-sc-dynamic-image p13n-product-image']"));
		imageElement.click();
		
		WebElement addtocartbutton = driver.findElement(By.xpath("//input[@id='add-to-cart-button']"));
		addtocartbutton.click();
		
		WebElement accountList = driver.findElement(By.xpath("//span[@id='nav-link-accountList-nav-line-1']"));
		accountList.click();
	}

}
