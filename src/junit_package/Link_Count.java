package junit_package;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Link_Count {
	ChromeDriver driver;
	
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login() {
		List<WebElement>li=driver.findElements(By.tagName("a"));  // findelements for storing multiple elements  //tagname for locating specific tag
	    int linkcount=li.size();
	    System.out.println("Number of links available:" +linkcount);
	    
	    
	    if(linkcount==30) {
	    	System.out.println("True");
	    }
	    else {
	    	System.out.println("False");
	    }
	    
	    
	    for (WebElement e:li) {
	    	String link=e.getDomAttribute("href");		//<a href="www.facebook.com">
	    	String Linktext=e.getText();
	    	System.out.println(link+"---"+Linktext);
	}
}
	
	@After
	public void teardown() {
		driver.quit();
	}
}