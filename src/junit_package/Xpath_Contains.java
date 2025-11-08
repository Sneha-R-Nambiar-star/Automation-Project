package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Contains {
	ChromeDriver driver;
	
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void login() {
		WebElement mail=driver.findElement(By.xpath("//input[contains(@id,'login')]"));
		mail.sendKeys("abc@gmail.com");
		
		WebElement home=driver.findElement(By.xpath("//a[contains(text(),'Rediff Home')]"));
		home.click();
	}
}
