package junit_package;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Responsecodepgfb {
	ChromeDriver driver;
	@Before
	public void setup() 
	{
		driver =new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
	}
	@Test
	public void fblogin() 
	{
		List<WebElement> li=driver.findElements(By.tagName("a"));
		System.out.println("total no of linkS="+li.size());
		
		for(WebElement ele:li)
		{
			String link = ele.getDomAttribute("href");
			verify(link);
		}
	}
	private void verify(String link) 
	
	
	{
		try 
		{
			URI ob=new URI(link);
			HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
			if(con.getResponseCode()==200)
			{
				System.out.println("broken link response code is 200---"+link);
			}
			if(con.getResponseCode()==400)
			{
				
			System.out.println("broken link response code is 400---"+link);
			}
			else 
			{
				System.out.println("invalid link"+link);
			}
			
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		
	}
	@After
	public void teardown()
	{
		driver.quit();
	}

}
