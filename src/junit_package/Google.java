package junit_package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google {
	ChromeDriver driver;
	
	@Before
	public void setup() {
		 driver=new ChromeDriver();
		 driver.get("https://www.google.com/");
	}
	
	@Test
	public void titleverification(){
		String actualtitle=driver.getTitle();
		System.out.println("actualtile");
		String expectedtitle="Google";
		if (expectedtitle.equals(actualtitle)) {
			System.out.println("Title match");
		}
		else {
			System.out.println("Not matching");
		}
	}
	
	@After
	public void Teardown() {
		driver.quit();
	}
}
