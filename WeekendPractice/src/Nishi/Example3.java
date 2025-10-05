package Nishi;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Example3 {

	public static void main(String[] args) {
		//Launch chrome web brower
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
	      
		WebDriver driver= new ChromeDriver();	
	    
		//launch Eroom web page
		driver.get("https:\\www.google.com");

		//capture title of webpage and print
		String title=driver.getTitle();
		System.out.println("page Title: "+ title);
		
		//capture url of the webpage
		System.out.println("URL: " +driver.getCurrentUrl());
	
		//caputre page source
		System.out.println(driver.getPageSource());
		
	}

}
