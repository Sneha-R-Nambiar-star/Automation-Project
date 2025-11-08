package junit_package;
	

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

	public class Kp2{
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
	    	 WebElement username=driver.findElement(By.id("ulogin"));
	    	 username.sendKeys("abcde");
	    	 
	    	 WebElement password=driver.findElement(By.id("upass"));
	    	 password.sendKeys("12345");
	    	 
	    	 WebElement loginbtn=driver.findElement(By.id("sub_logbtn"));
	    	 loginbtn.click();
	    	 System.out.println("Login successfull");
	   
	     }
	}

