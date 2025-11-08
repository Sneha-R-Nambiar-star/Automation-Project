package selenium_works;

import org.openqa.selenium.chrome.ChromeDriver;

public class Demo_selenium {

	public static void main(String[] args) {
		ChromeDriver driver=new  ChromeDriver();	//to launch browser, add jar files properly for 
		//getting suggestions
		driver.get("https://www.google.com/");
		String actualtitle=driver.getTitle();	//retrieves the page title
		System.out.println(actualtitle);
		
		
		
		
		
		
		
		
		
		
		
		//driver.close();	//for closing the site
		driver.quit();
		
		
	}

}
