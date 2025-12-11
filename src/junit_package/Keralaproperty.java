package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Keralaproperty {

	ChromeDriver driver;
	@Before
	public void setup() {
		driver =new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	@Test
	public void frm_login() {
		WebElement ulogin=driver.findElement(By.id("ulogin"));
		ulogin.sendKeys("adheenaouseph");
		
		WebElement upass=driver.findElement(By.id("upass"));
		upass.sendKeys("adheena123");
		
		WebElement sub_logbtn= driver.findElement(By.id("sub_logbtn"));
		sub_logbtn.click();
	}
	

}
