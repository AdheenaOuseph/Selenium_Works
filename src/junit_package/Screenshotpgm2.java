package junit_package;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshotpgm2 {
	ChromeDriver driver;
	
	@Before
	public void setup() 
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	}
	@Test
	public void screenshotmethod() throws IOException, InterruptedException {
		File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s,new File("./Screenshot/amazon.png"));
		
		System.out.println("screenshot saved successfully");
		//scroll down the browser
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("scrollBy(0,2500)");
		
		Thread.sleep(3000);
		
		File s3=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s3,new File("./Screenshot/screenshotdemo.png"));
		

	}
	
	
	

}
