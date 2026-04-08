package org.test;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.ultility.BaseClass;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Sample extends BaseClass {
	
	
	public static void main(String[] args) {
		
		//WebDriverManager.chromedriver().setup();
		
		//WebDriver driver =new ChromeDriver();
		
		WebDriver driver = BrowserLaunch();
		
		
		driver.get("https://www.facebook.com");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		
		WebElement txtuser = driver.findElement(By.name("email"));
		
		txtuser.sendKeys("Kiruba");
		
		WebElement passwrd = driver.findElement(By.name("pass"));
		
		passwrd.sendKeys("password");
		
		WebElement login = driver.findElement(By.xpath("//div[@role='button']"));
		
		login.click();
		
	}

}
