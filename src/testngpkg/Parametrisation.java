package testngpkg;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parametrisation {
	@Parameters("s")
	@Test
	public void test1(String s) {
		System.out.println("Test1method");
		System.out.println(s);
	}

}
