package pomtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomclass.Fblogin_Pf;


public class Fblogin_Pftest {
		WebDriver driver;
		@BeforeTest
		public void setup() {
			driver=new ChromeDriver();
			driver.get("https://www.facebook.com/");
			driver.manage().window().maximize();
		}
		
		@Test
		public void loginfb() {
			 Fblogin_Pf obj=new Fblogin_Pf(driver);
			 obj.setvalues("abc@gmail","abc123 nu");
			 obj.login();
			
		}
}
