package junit_package;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Fblinks {

	ChromeDriver driver;
	
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}
	
	@Test
	public void link() {
		List<WebElement> li= driver.findElements(By.tagName("a"));
		
		int linkcount =li.size();
		System.out.println("linkcount");
	
		if(linkcount==30) 
		{
			System.out.println("True");
		}
		else 
		{
			System.out.println("False");
		}
		
		for(WebElement e:li) 
		{
			String lin =e.getDomAttribute("href");  //links
			String linktext=e.getText();
			System.out.println(lin + "---"+ linktext); // text
		}
	}
	@After
	public void teardown() {
		driver.quit();
	}

}
