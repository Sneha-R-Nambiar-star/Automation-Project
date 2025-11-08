package testNG_package;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Data_Driven {
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws Exception {
		FileInputStream f=new FileInputStream("C:\\Users\\sneha\\Downloads\\logindetails.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(f);
		XSSFSheet sh=wb.getSheet("Login");
		int  rowcount = sh.getLastRowNum();
		
		for(int i=1;i<=rowcount;i++)
		{
			String username=sh.getRow(i).getCell(0).getStringCellValue();
			String password=sh.getRow(i).getCell(1).getStringCellValue();
			
			System.out.println("username=" + username);
			System.out.println("password=" + password);
			
			driver.navigate().refresh();
			
			driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys("username");
			driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("password");
			Thread.sleep(3000);
			driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
			
			
			String expurl="https://practicetestautomation.com/logged-in-successfully/";
			String actualurl=driver.getCurrentUrl();
			
			if(expurl.equals(actualurl)) {
				System.out.println("success");
			}
			else {
				System.out.println("Fail");
			}
		}
	}
}
