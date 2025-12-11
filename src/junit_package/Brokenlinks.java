package junit_package;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Brokenlinks {
	
	String url="https://www.google.com/?zx=1762363031183&no_sw_cr=1";
	@Test
	public void linktest() throws Exception{
		URI ob=new URI(url);
		URL link=ob.toURL();
		HttpURLConnection con =(HttpURLConnection)link.openConnection();
		
		int respcode= con.getResponseCode();
		
		System.out.println("Response code: "+respcode);
	}
	
}
