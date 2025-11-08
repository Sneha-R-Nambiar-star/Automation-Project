package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_text_prgrm {
	ChromeDriver driver;
	
	
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
}

	@Test
	public void fb() {
		WebElement heading=driver.findElement(By.xpath("//*[@id=\"content\"]/div/div/div/div[1]/h2"));
	   // heading.getText();	
			System.out.println(heading.getText());	
	}
}