package pomclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Fblogin_Page {
		WebDriver driver;
		
		//object repository without using page factory
		By fbemail=By.id("email");
		By fbpswrd=By.id("pass");
		By fblogin=By.id("login");
		
		//constructor
		public Fblogin_Page(WebDriver driver) {
			this.driver=driver;		//browser details will pass into the instance variable 
		}
		
		//setvalues method 
		public void setvalues(String email,String password) {
			driver.findElement(fbemail).sendKeys(email);
			driver.findElement(fbpswrd).sendKeys(password);
		}
		
		//method for login
		public void login() {
			driver.findElement(fblogin).click();
		}
}
