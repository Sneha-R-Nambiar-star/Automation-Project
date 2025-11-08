package pomtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomclass.Fblogin_Page;

public class Fblogin_Test {
		WebDriver driver;
		@BeforeTest
		public void setup() {
			driver=new ChromeDriver();
			driver.get("https://www.facebook.com/");
			driver.manage().window().maximize();
		}
		
		@Test
		public void loginfb() {
			Fblogin_Page obj=new Fblogin_Page(driver);
			obj.setvalues("abc@gmail", "abc123");
			obj.login();
		}
}
