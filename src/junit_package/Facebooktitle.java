package junit_package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebooktitle {
	ChromeDriver driver;
	@Before
	public void setup() 
	{
		driver =new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
	}
	@Test
	public void Title()
	{
		String exp_title="Facebook - log in or sign up";
		
		String act_Title=driver.getTitle();
		
		System.out.println(act_Title);
		
		if(exp_title.equals(act_Title))
		{
			System.out.println("Title is matching");
		}
		else 
		{
			System.out.println("Title not matching");
		}
		
	}
	@After
	public void teardown() {
		driver.quit();
		//driver.close(); to close the browser window
	}

}
