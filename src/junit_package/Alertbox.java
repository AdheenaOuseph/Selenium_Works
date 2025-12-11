package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertbox {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("file:///C:/Users/Adheena%20Ouseph/Desktop/alert.html");
		driver.manage().window().maximize();
	}
	@Test
	public void alertcheck() throws Exception {
		WebElement button=driver.findElement(By.xpath("//input[@type='button']"));
		button.click();
		Alert alrt = driver.switchTo().alert();
		alrt.accept();  //ok to alert
		
		Thread.sleep(2000);
		
		//alrt.dismiss(); //to cancel alert
		
		
		WebElement firstname=driver.findElement(By.xpath("//input[@name='firstname']"));
		firstname.sendKeys("Adheena");
		
		WebElement lastname=driver.findElement(By.xpath("//input[@name='lastname']"));
		lastname.sendKeys("Ouseph");
		
		WebElement submit = driver.findElement(By.xpath("//input[@type='submit']"));
		submit.click();
		
	}
	

}
