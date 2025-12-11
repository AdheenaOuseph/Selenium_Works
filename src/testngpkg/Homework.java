package testngpkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Homework {
	ChromeDriver driver;
	
	@BeforeTest
	
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://webdriveruniversity.com/Actions/index.html");
		driver.manage().window().maximize();
		
	}
	@Test
	public void check() throws InterruptedException 
	{
		WebElement drag=driver.findElement(By.xpath("//*[@id=\"draggable\"]"));
		WebElement drop=driver.findElement(By.xpath("//*[@id=\"droppable\"]"));
		Actions act= new Actions(driver);
		act.dragAndDrop(drag, drop).perform();
		
		Thread.sleep(1000);
		
		WebElement doubleclick = driver.findElement(By.xpath("//*[@id=\"double-click\"]"));
		Actions act1=new Actions(driver);
		act1.doubleClick(doubleclick).perform();
		
		Thread.sleep(1000);
		
		
		WebElement mousehover = driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[1]/button"));
		Actions act3 = new Actions(driver);
		act3.moveToElement(mousehover).perform();
		
		Thread.sleep(1000);
		
		WebElement link1=driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[1]/div/a"));
		link1.click();
		Alert alrt = driver.switchTo().alert();
		alrt.accept();
		
		Thread.sleep(1000);
		
		WebElement mousehover2= driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[2]/button"));
		Actions act4 = new Actions(driver);
		act4.moveToElement(mousehover2).perform();
		
		Thread.sleep(1000);
		
		WebElement secondlink1=driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[2]/div/a"));
		secondlink1.click();
		Alert alrt1 = driver.switchTo().alert();
		alrt1.accept();
		
		Thread.sleep(1000);
		
		WebElement mousehover3= driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[3]/button"));
		Actions act5 = new Actions(driver);
		act5.moveToElement(mousehover3).perform();
		
		Thread.sleep(1000);
		
		WebElement thirdlink1=driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[3]/div/a[1]"));
		thirdlink1.click();
		Alert alrt2 = driver.switchTo().alert();
		alrt2.accept();
		
		Thread.sleep(1000);
		
		WebElement thirdlink2=driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[3]/div/a[2]"));
		thirdlink2.click();
		Alert alrt3 = driver.switchTo().alert();
		alrt3.accept();
		
		Thread.sleep(1000);
		
		WebElement hold=driver.findElement(By.xpath("//*[@id=\"click-box\"]"));
		Actions act2=new Actions(driver);
		act2.clickAndHold(hold).perform();
		
		Thread.sleep(1000);

	}
	@AfterTest
	public void teardown() 
	{
		driver.quit();
	}

}
