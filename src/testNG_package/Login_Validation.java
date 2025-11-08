package testNG_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Login_Validation {
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login() {
		WebElement username=driver.findElement(By.xpath("//*[@id=\"username\"]"));
		username.sendKeys("student");
		
		WebElement password=driver.findElement(By.xpath("//*[@id=\"password\"]"));
		password.sendKeys("Password123");
		
		WebElement btn=driver.findElement(By.xpath("//*[@id=\"submit\"]"));
		btn.click();
		
	    String expectedurl="https://practicetestautomation.com/logged-in-successfully/";
	    String actualurl=driver.getCurrentUrl();
	    System.out.println(actualurl);
	    
	    if(actualurl.equals(expectedurl)) {				//This if else is used for login validation
	    	System.out.println("Login successfull");
	    }
	    else {
	    	System.out.println("Login fail");
	    }
	    	
	}
}
