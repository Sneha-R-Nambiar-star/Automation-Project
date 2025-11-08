package junit_package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Keralaproperty_Xpath {
	ChromeDriver driver;
	
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/");
		driver.manage().window().maximize();
		System.out.println("login");
	}
	
	@Test
	public void login() {
		WebElement username=driver.findElement(By.xpath("//input[@id=\"ulogin\"]"));
		username.sendKeys("abcd");
		
		WebElement password=driver.findElement(By.xpath("//input[@id=\"upass\"]"));
		password.sendKeys("12345");
		
		WebElement loginbtn=driver.findElement(By.xpath("//input[@id=\"sub_logbtn\"]"));
		loginbtn.click();
		
	}
	
	@After
	public void clslog() {
		driver.quit();
		System.out.println("success");
	}
}
