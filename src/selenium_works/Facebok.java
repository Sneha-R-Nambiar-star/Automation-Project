package selenium_works;

import org.openqa.selenium.chrome.ChromeDriver;

public class Facebok {

	public static void main(String[] args) {
		ChromeDriver driver=new  ChromeDriver();	//to launch browser, add jar files properly for 
		//getting suggestions
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		String actualtitle=driver.getTitle();	//retrieves the page title
		System.out.println(actualtitle);
		String expectedtitle="Facebook";
		
		if(actualtitle.equals(expectedtitle)) {
			System.out.println("Title match");
		}
		else {
			System.out.println("Title is not match");
		}
		
		
		//driver.close();
		driver.quit();


	}

}
