//package testNG_package;
//
//import java.awt.AWTException;
//import java.awt.Robot;
//import java.awt.Toolkit;
//import java.awt.datatransfer.StringSelection;
//import java.awt.event.KeyEvent;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Test;
//
//public class Robot_class {
//	ChromeDriver driver;
//	@BeforeTest
//	public void setup() {
//		driver=new ChromeDriver();
//		driver.get("https://www.ilovepdf.com/pdf_to_word");
//		driver.manage().window().maximize();
//	}
//	
//	@Test
//	public void log() throws Exception {
//		WebElement upldbtn=driver.findElement(By.xpath("//*[@id=\"pickfiles\"]/svg"));
//		upldbtn.click();
//		
//		fileupload("\"C:\\Users\\sneha\\Downloads\\SELENIUM NOTES.pdf\"");
//	}
//
//	public void fileupload(String p) throws AWTException {
//		StringSelection strSelection=new StringSelection(p);
//		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(strSelection, strSelection);//set the file path to clipboard
//		
//		Robot rob=new Robot();
//		rob.delay(3000);
//		
//		rob.keyPress(KeyEvent.VK_CONTROL);
//		rob.keyPress(KeyEvent.VK_V);
//		rob.keyRelease(KeyEvent.VK_V);
//		rob.keyRelease(KeyEvent.VK_CONTROL);
//		
//		rob.keyPress(KeyEvent.VK_CONTROL);
//		rob.keyRelease(KeyEvent.VK_V);
//		
//	}//"C:\Users\sneha\Downloads\Action cls qn1.txt"
//	
//	
//}


package testNG_package;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Robot_class {

	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://www.ilovepdf.com/pdf_to_word");
		driver.manage().window().maximize();
	}
	@Test
	public void upload() throws AWTException 
	{
		WebElement uploadbtn=driver.findElement(By.xpath("//*[@id=\"pickfiles\"]"));
		uploadbtn.click();
		
		fileupload("\"C:\\Users\\sneha\\Downloads\\COSMOS BUG REPORT - Bug Report (1).pdf\"");
	}
	public void fileupload(String p) throws AWTException {
		StringSelection strSelection = new StringSelection(p);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(strSelection, null);
		
		Robot rob=new Robot();
		rob.delay(3000);
		
		rob.keyPress(KeyEvent.VK_CONTROL);
		rob.keyPress(KeyEvent.VK_V);
		rob.keyRelease(KeyEvent.VK_V);

		rob.keyRelease(KeyEvent.VK_CONTROL);
		
		rob.keyPress(KeyEvent.VK_ENTER);
		rob.keyRelease(KeyEvent.VK_ENTER);



	}
	
}
