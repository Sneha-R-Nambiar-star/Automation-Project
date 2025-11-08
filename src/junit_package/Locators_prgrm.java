package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators_prgrm {
	ChromeDriver driver;
			
	@Before
		public void setup() {
			driver=new ChromeDriver();
			driver.get("https://www.facebook.com/");
			driver.manage().window().maximize();
	}
	
    @Test        //is mandatory for running without @test it will not run 
       public void login() {
    	System.out.println("Login Page");
    	driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
    	driver.findElement(By.name("pass")).sendKeys("abc@2025");
    	driver.findElement(By.name("login")).click();	//for clicking buttons 
    	
    	
    }
      
    
    
    
}

