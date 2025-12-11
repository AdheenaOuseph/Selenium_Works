package testngpkg;

import org.testng.annotations.Test;

public class Prioritypgm {
	@Test
	public void abc()         //execute first
	{
		System.out.println("abc method");
	}
	@Test
	public void xyz() 
	{
		System.out.println("xyz method");
	}
	@Test
	public void lmn()         //execute second based on method alphabet order
	{
		System.out.println("lmn method");
	}

}
