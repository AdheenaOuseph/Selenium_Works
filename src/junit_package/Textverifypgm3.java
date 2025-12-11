package junit_package;

import org.openqa.selenium.chrome.ChromeDriver;

public class Textverifypgm3 {

	public static void main(String[] args) {
		
		ChromeDriver driver= new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		
		String src=driver.getPageSource();  //To get the source code of the page
		
		if(src.contains("google")) {
			
			System.out.println("Pass");
		}
		else {
			System.out.println("Fail");
		}
		
		driver.close();

	}

}
