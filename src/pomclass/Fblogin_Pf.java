package pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Fblogin_Pf {
	WebDriver driver;
	
	@FindBy(id="email") WebElement fbemail;
	@FindBy(id="password") WebElement fbpassword;
	@FindBy(name="login") WebElement fbloginbtn;
	
	
	//constructor
	public Fblogin_Pf (WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public void setvalues(String email,String password) {
		fbemail.sendKeys(email);
		fbpassword.sendKeys(password);
	}
	
	
	public void login() {
		fbloginbtn.click();
	}
}
