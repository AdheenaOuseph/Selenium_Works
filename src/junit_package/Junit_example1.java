package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Junit_example1 {
	ChromeDriver driver ; //declared globally so it can be used in any methods

	@Before
	public void setup() 
	{
		
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		
		
	}
	
	@Test
	public void title()
	{
		String expected_title="Google";
		
		String act_title=driver.getTitle();
		if(expected_title.equals(act_title)) {
			System.out.println("Title Matching");
		}
		else {
			System.out.println("Title not Matching");
		}
		
	}
}
