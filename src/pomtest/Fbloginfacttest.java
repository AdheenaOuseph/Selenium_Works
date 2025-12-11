package pomtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomcls.Fbloginfact;

public class Fbloginfacttest {
	WebDriver driver;
	
	@BeforeTest
	public void setup() 
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	@Test
	public void testlogin() {
		Fbloginfact ob1 = new Fbloginfact(driver);
		
		ob1.setvalues("bv@gmail.com", "adadc");
		ob1.login();
	}
	
	
	

}
