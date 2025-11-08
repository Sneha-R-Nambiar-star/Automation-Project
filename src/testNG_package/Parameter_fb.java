package testNG_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameter_fb {
    ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver =new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Parameters({"username","password"})
	@Test
	public void login(String username,String password) {
		System.out.println(username);
		System.out.println(password);
		
		WebElement un=driver.findElement(By.xpath("//input[@id='email']"));
		un.sendKeys(username);
		
		WebElement pass=driver.findElement(By.xpath("//input[@id='pass']"));
		pass.sendKeys(password);
		
		WebElement lognbtn=driver.findElement(By.xpath("//button[@name='login']"));
		lognbtn.click();
		
		System.out.println("login successfull");
		}
	
      @AfterTest 
      public void teardown() {
    	  driver.quit();
    	  
      }
}
