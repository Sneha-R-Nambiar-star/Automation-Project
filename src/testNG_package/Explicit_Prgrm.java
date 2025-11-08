package testNG_package;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test; 
	public class Explicit_Prgrm {
		ChromeDriver driver;
		
		@BeforeTest
		public void setup() {
			driver=new ChromeDriver();
			driver.get("https://www.ebay.com/");
			driver.manage().window().maximize();
		}
		
		@Test
		public void login() throws InterruptedException {
			WebDriverWait Wait=new WebDriverWait(driver,Duration.ofSeconds(20));
			WebElement electro=driver.findElement(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[3]/a"));
			Actions act=new Actions(driver);
			act.moveToElement(electro).perform();
			Wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a"))).click();
			System.out.println("done");
			Thread.sleep(2000);
			
		}
		
	}

