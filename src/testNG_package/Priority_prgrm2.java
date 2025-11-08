package testNG_package;

import org.testng.annotations.Test;

public class Priority_prgrm2 {

	@Test(priority=2)
	public void abc() {
		System.out.println("abc");
	}
	
	@Test(priority=3)
	public void xyz() {
		System.out.println("xyz");
	}
	
	@Test(priority=1)		//sametest method have same prioirty thenrun by alphabetical order
	public void lmn() {
		System.out.println("lmn");
	}
}
	
