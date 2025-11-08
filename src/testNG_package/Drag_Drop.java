package testNG_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Drag_Drop {
	ChromeDriver driver;
	
	@BeforeTest
	public void setp() {
		driver=new ChromeDriver();
		driver.get("https://webdriveruniversity.com/Actions/index.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void drag() {
		WebElement src=driver.findElement(By.xpath("//*[@id=\"draggable\"]/p/b"));
		WebElement des=driver.findElement(By.xpath("//*[@id=\"droppable\"]/p/b"));
		Actions act=new Actions(driver);
		act.dragAndDrop(src, des);
		act.perform();
		System.out.println("Drag and drop done");
	}
}
