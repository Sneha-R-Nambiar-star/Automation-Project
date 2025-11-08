package testNG_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Fileupld_SendKeys {
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/upload/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void upload() {
		WebElement txtbox=driver.findElement(By.xpath("//*[@id=\"uploadfile_0\"]"));
		txtbox.sendKeys("C:\\Users\\sneha\\Downloads\\java_questions.pdf");
		System.out.println("done");
	}
}
