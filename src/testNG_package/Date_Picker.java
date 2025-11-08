package testNG_package;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Date_Picker {
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		driver.manage().window().maximize();
    }
	
	@Test
	public void log() throws Exception {
	WebElement date=driver.findElement(By.xpath("//*[@id=\'datepicker2\']"));
	date.sendKeys("17/10/2025");
	System.out.println("Date slctd");
	Thread.sleep(3000);
	
	WebElement dtp=driver.findElement(By.xpath("//*[@id=\'datepicker1\']"));
	dtp.click();
	
	datepick("August 2026", "14");
}

	private void datepick(String expmnth, String expdte) {
		
		while(true) {
			WebElement txt=driver.findElement(By.xpath("//*[@id=\'ui-datepicker-div\']/div/div"));
			String mnth=txt.getText();
			if(mnth.equalsIgnoreCase(expmnth)){
				break;
			}
			else {
				WebElement arrow=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]/span"));
				arrow.click();
				System.out.println("Done");
			}
		}
		//select date
		List<WebElement> date=driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
		for(WebElement d:date) {
			String datetext=d.getText();
			if(datetext.equals(expdte)) {
				d.click();
				System.out.println("Date selected");
				break;
			}
		}
			
	}
}
