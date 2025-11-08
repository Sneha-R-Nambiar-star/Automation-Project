package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Kerala_property {
     ChromeDriver driver;
     
     @Before
     public void setup() {
    	 driver = new ChromeDriver();
    	 driver.get("https://keralaproperty.in/");
    	 driver.manage().window().maximize();
     }
     
     @Test
     public void login() {
    	 System.out.println("Login Page");
    	 driver.findElement(By.id("ulogin")).sendKeys("abcde");
    	 driver.findElement(By.name("upass")).sendKeys("12345");
    	 driver.findElement(By.id("sub_logbtn")).click();
    	 
   
     }
}
