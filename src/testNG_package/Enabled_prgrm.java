package testNG_package;

import org.testng.annotations.Test;

public class Enabled_prgrm {

	@Test(priority=2,enabled=false)	//this method is not work cz, it is disabled
	public void abc() {
		System.out.println("abc");
	}
	
	@Test(priority=3)
	public void xyz() {
		System.out.println("xyz");
	}
	
	@Test(priority=1)		//sametest method have same priority then run by alphabetical order
	public void lmn() {
		System.out.println("lmn");
	}
}
