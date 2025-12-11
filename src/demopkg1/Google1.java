package demopkg1;

import org.openqa.selenium.chrome.ChromeDriver;

public class Google1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		
		
		String expected_title="Google";
		String actual_title=driver.getTitle();
		
		if(expected_title.equals(actual_title))
		{
			System.out.println("Title matching");
		}
		else {
			System.out.println("Title  not matching");
		}

	}

}

