package testngpkg;

import org.testng.annotations.Test;

public class Enabledpgm {
	@Test(priority=2)
	public void abc()         
	{
		System.out.println("abc method");
	}
	
	@Test(priority=1)
	public void xyz() 
	{
		System.out.println("xyz method");
	}
	
	@Test(priority=3,enabled=false)  // temporary disabled
	public void lmn()       
	{
		System.out.println("lmn method");
	}
	//if same priority  repeated it work on the alphabetic order
	
	@Test(priority=4,invocationCount=3)  
	public void def() {
		System.out.println("def method");
	}
	

}

