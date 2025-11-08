package junit_package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_prgrm {
	ChromeDriver driver;
	
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/sneha/Desktop/SELENIUM%20WORKS/Alert.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void display() throws Exception {
		
		WebElement Alertbtn=driver.findElement(By.xpath("//input[@value='Display alert box']"));
		Alertbtn.click();
		
	    Thread.sleep(2000);
		
		Alert a=driver.switchTo().alert();	//switch to alert box
		a.accept();	//ok
		
		WebElement firstname=driver.findElement(By.xpath("//input[@name='firstname']"));
		firstname.sendKeys("sne");
		
		WebElement lastname=driver.findElement(By.xpath("//input[@name='lastname']"));
		lastname.sendKeys("r");
		
		WebElement submit=driver.findElement(By.xpath("//input[@value='submit']"));
		submit.click();
		
		System.out.println("Login successful");
		
		}
	
	@After
	public void tearDown() {
		driver.quit();
	}
}
