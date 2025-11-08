package testNG_package;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Sauce_Demo {
		ChromeDriver driver;
    @BeforeTest
    public void setup() {
    	driver=new ChromeDriver();
    	driver.get("https://www.saucedemo.com/");
    	driver.manage().window().maximize();
    }
    
    @Test
    public void demo() throws Exception {
    	FileInputStream f=new FileInputStream("");
    	XSSFWorkbook wb=new XSSFWorkbook(f);
    	XSSFSheet sh=wb.getSheet("");
    	int rowcount=sh.getLastRowNum();
    	
    	for(int i=1;i<=rowcount;i++) {
    		
    		String username=sh.getRow(i).getCell(0).getStringCellValue();
    		String password=sh.getRow(i).getCell(1).getStringCellValue();
    		
    		System.out.println("username=" +username);
    		System.out.println("password=" +password);
    		
    		driver.navigate().refresh();
    		
    		driver.findElement(By.xpath("//*[@id=\'user-name\']")).sendKeys("username");
    		driver.findElement(By.xpath("//*[@id=\'password\']")).sendKeys("password");
    		Thread.sleep(3000);
    		driver.findElement(By.xpath("//*[@id=\'login-button\']")).click();
    		
    		String expurl="https://www.saucedemo.com/inventory.html";
    		String actualurl=driver.getCurrentUrl();
    		
    		if(expurl.equals(actualurl)) {
    			System.out.println("Suucessfull");
    		}else {
    			System.out.println("Fail");
    		}
    	}
    }
}
