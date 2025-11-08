package testNG_package;

import java.io.File;
import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadriven_Swaglabs {
    ChromeDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
    }

    @Test
    public void login() throws Exception {
        FileInputStream f = new FileInputStream("\"C:\\Users\\sneha\\Downloads\\Login.xlsx\"");
        XSSFWorkbook wb = new XSSFWorkbook(f);
        XSSFSheet sh = wb.getSheet("Login");
        int rowcount = sh.getLastRowNum();

        for (int i = 1; i <= rowcount; i++) {
            String username = sh.getRow(i).getCell(0).getStringCellValue();
            String password = sh.getRow(i).getCell(1).getStringCellValue();

            System.out.println("Username: " + username);
            System.out.println("Password: " + password);

            driver.navigate().refresh();
            driver.findElement(By.id("user-name")).clear();
            driver.findElement(By.id("password")).clear();

            driver.findElement(By.id("user-name")).sendKeys(username);
            driver.findElement(By.id("password")).sendKeys(password);
            driver.findElement(By.id("login-button")).click();

            String expected = "https://www.saucedemo.com/inventory.html";
            String actual = driver.getCurrentUrl();

            if (expected.equals(actual)) {
                System.out.println("Login success");
            } else {
                System.out.println("Login failed");
                continue; // Skip rest of steps for invalid login
            }

            // Sort dropdown
            WebElement dropdown = driver.findElement(By.className("product_sort_container"));
            new Select(dropdown).selectByValue("az");

            // Add to cart
            driver.findElement(By.xpath("//button[text()='Add to cart']")).click();

            // Checkout process
            driver.findElement(By.id("shopping_cart_container")).click();
            driver.findElement(By.id("checkout")).click();
            driver.findElement(By.id("first-name")).sendKeys("Sneha");
            driver.findElement(By.id("last-name")).sendKeys("Nambiar");
            driver.findElement(By.id("postal-code")).sendKeys("456");
            driver.findElement(By.id("continue")).click();

            Thread.sleep(2000);
            driver.findElement(By.id("finish")).click();

            // Take screenshot
            File s = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileHandler.copy(s, new File("C:\\Users\\Sanjay\\Desktop\\selenium_works\\sc\\SWlogin.png"));

            // Logout
            driver.findElement(By.id("back-to-products")).click();
            driver.findElement(By.id("react-burger-menu-btn")).click();
            Thread.sleep(2000);
            driver.findElement(By.id("logout_sidebar_link")).click();
        }

        wb.close();
        f.close();
    }

    @AfterTest
    public void closeBrowser() {
        driver.quit();
    }
}