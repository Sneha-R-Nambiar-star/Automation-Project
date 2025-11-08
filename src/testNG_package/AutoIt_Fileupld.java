package testNG_package;

import java.awt.AWTException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AutoIt_Fileupld {
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://www.ilovepdf.com/pdf_to_word");
		driver.manage().window().maximize();
	}
	
	@Test
	public void upload() throws AWTException, Exception 
	{
		WebElement uploadbtn=driver.findElement(By.xpath("//*[@id=\"pickfiles\"]"));
		uploadbtn.click();
		Thread.sleep(5000);
		
		Runtime.getRuntime().exec("\"C:\\Users\\sneha\\Desktop\\Selenium Works\\AutoIT\\File_Upld.exe\"");
		Thread.sleep(5000);
}
}