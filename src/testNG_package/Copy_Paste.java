package testNG_package;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Copy_Paste {
		ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void login() throws InterruptedException {
		WebElement fullname=driver.findElement(By.xpath("//input[@placeholder='Enter your full name']"));
		fullname.sendKeys("abcd");
		
		Actions act=new Actions(driver);
		act.keyDown(fullname,Keys.CONTROL).sendKeys("a");	//keys.contorl to press the control key
		act.keyUp(Keys.CONTROL);							//release the control key
		act.keyDown(fullname,Keys.CONTROL).sendKeys("c");
		act.keyUp(Keys.CONTROL);
		
		WebElement mail=driver.findElement(By.xpath("//input[contains(@id,'login')]"));
		act.keyDown(mail,Keys.CONTROL).sendKeys("v");
		act.keyUp(Keys.CONTROL);
		act.perform();										//execute the methods in action class
		
		Thread.sleep(2000);
		System.out.println("successfully coppy pasted");
	}
	
}
