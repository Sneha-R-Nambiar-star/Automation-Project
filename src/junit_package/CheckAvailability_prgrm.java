package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckAvailability_prgrm {
	ChromeDriver driver;
	 
	 @Before
	 public void setup() {
		 driver=new ChromeDriver();
		 driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		 driver.manage().window().maximize();
		 
	 }
	 
	 @Test
	 public void availabilty() {
		 WebElement check=driver.findElement(By.xpath("//input[@class=\"btn_checkavail button\"]"));
		 String ExpectedText="Check availability";
		 String ActualText=check.getDomAttribute("value");
		 System.out.println(ActualText);
		 
		 if(ExpectedText.equals(ActualText)) {
			 System.out.println("matching");
		 }
		 else {
			 System.out.println("not matching");
		 }
		 
}
}