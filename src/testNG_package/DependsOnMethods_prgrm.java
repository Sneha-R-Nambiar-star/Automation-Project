package testNG_package;

import org.testng.annotations.Test;

public class DependsOnMethods_prgrm {

	@Test
	public void reg() {
		System.out.println("registration method");
	}
	
	@Test(dependsOnMethods = "reg",enabled=false)
	public void log() {
		System.out.println("login method");
	}
	
	@Test(dependsOnMethods = {"reg","log"})
	public void home() {
		System.out.println("home method");
	}
	
	
}


