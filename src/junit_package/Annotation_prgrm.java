package junit_package;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class Annotation_prgrm {
       
	@BeforeClass
       public static void method1() {
    	   System.out.println("@BeforeClass annotation");
       }
	
     @Before
     public void method2() {
    	 System.out.println("@Before annotation");
     }
     
    @Test
    public void method3() {
    	System.out.println("@Test1 annotation");
    }
    
    @Test
    public void method4() {
    	System.out.println("@Test2 annotation");
    }
    
    @After
   public void method5() {
   	System.out.println("@After annotation");
    }
    
    @AfterClass
    public static void method6() {
    	System.out.println("@AfterClass annotation");
    }
}
