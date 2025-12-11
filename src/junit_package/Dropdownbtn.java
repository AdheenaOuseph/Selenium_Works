package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdownbtn {
	ChromeDriver driver;
	
	@Before
	public void setup() 
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	@Test
	public void googlesearch() {
		WebElement day=driver.findElement(By.xpath("//select[@class='day']"));
		Select ob = new Select(day);
		ob.selectByValue("02");
		
		
		WebElement month=driver.findElement(By.xpath("//select[@class='middle month']"));
		Select ob1 = new Select(month);
		ob1.selectByVisibleText("FEB");
		
		
		WebElement yr=driver.findElement(By.xpath("//select[@class='year']"));
		Select ob2 = new Select(yr);
		ob2.selectByIndex(1);
	}

}
