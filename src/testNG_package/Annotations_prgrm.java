package testNG_package;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotations_prgrm {

	@BeforeTest
	public void setup() {
		System.out.println("BeforeTest");
	}
	
	@BeforeMethod
	public void display() {
		System.out.println("Before method");
	}
	
	@Test
	public void test1() {
		System.out.println("Test1 method");
	}
	
	@Test
	public void test2() {
		System.out.println("Test2 method");
	}
	
	@Test
	public void test3() {
		System.out.println("Test3 method");
	}
	
	@AfterMethod
	public void dis() {
		System.out.println("After method");
	}
	
	@AfterTest
	public void teardown() {
		System.out.println("Test method");
	}
}
