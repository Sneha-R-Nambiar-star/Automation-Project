package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Relative_Xpath {
	ChromeDriver driver;
	
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login() {
		WebElement username=driver.findElement(By.xpath("//input[@id=\"email\"]"));
		username.sendKeys("abcd@gmail.com");
		
		WebElement password=driver.findElement(By.xpath("//input[@id=\"pass\"]"));
		password.sendKeys("12345");
		
		WebElement loginbtn=driver.findElement(By.xpath("//button[@name=\"login\"]"));
		loginbtn.click();
		System.out.println("login successfull");
	}
}
