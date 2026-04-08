package org.ultility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	 
	public static WebDriver BrowserLaunch() {
		
         WebDriverManager.chromedriver().setup();
		
		 WebDriver driver =new ChromeDriver();
		return driver;
		 
		 
		
		
		
		
		
		
		
		
		
		

	}

	   
	
	
	
	
	
	
	

}
//public static int test() {
//int a=10;
//System.out.println(a);
//System.out.println("test");
//return a;
//}
// public static String test2() {
//   String b="";
  // System.out.println(b);
//	System.out.println("test2");
  // return b;
//}