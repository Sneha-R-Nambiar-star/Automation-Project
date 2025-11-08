package testNG_package;
//
//import org.openqa.selenium.Alert;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Actions;
//import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Test;
//
//public class Action_Classpg2 {
//	ChromeDriver driver;
//	
//	@BeforeTest
//	public void setup() {
//		driver=new ChromeDriver();
//		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
//		driver.manage().window().maximize();
//		
//	}
//	
//	@Test
//	public void login() throws InterruptedException {
//		WebElement rightclick=driver.findElement(By.xpath("//*[@id=\\\"authentication\\\"]/span"));
//		Actions act=new Actions(driver);
//		act.contextClick(rightclick);
//		act.perform();
//		System.out.println("success");
//		Thread.sleep(2000);
//		
//		WebElement edit=driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]/span"));
//		edit.click();
//		
//		Alert a=driver.switchTo().alert();
//		a.accept();
//		
//		WebElement doublebtn=driver.findElement(By.xpath("//*[@id=\\\"authentication\\\"]/button\""));
//		act.doubleClick( doublebtn);
//		act.perform();
//		System.out.println("success");
//		Thread.sleep(2000);
//	}
//}


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Action_Classpg2 {
	ChromeDriver driver;
@BeforeTest
public void setup() {
	driver = new ChromeDriver();
	driver.get("https://demo.guru99.com/test/simple_context_menu.html");
	driver.manage().window().maximize();
	
}
@Test
public void login() throws InterruptedException {
	WebElement rightbtn=driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
	Actions act=new Actions(driver);
	act.contextClick(rightbtn);
	act.perform();
	System.out.println("right click completed successfully");
	Thread.sleep(2000);
	
	WebElement edit=driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]/span"));
	edit.click();
	
	Alert a=driver.switchTo().alert();
	a.accept();
	
	WebElement doublebtn=driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
	act.doubleClick(doublebtn);
	act.perform();
	System.out.println("Double clicked completed successfully");
	Thread.sleep(2000);
}
@AfterTest
public void teardown() {
	driver.quit();
}
}