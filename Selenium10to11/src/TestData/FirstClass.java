package TestData;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class FirstClass {

	public static void main(String[] args) {
		
		//Launch chrome web Browser
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		//Launch Eroomrent webpage
		
		driver.get("https://shivaconceptsolution.com");
		
	//capture title of webpage and print
		String title=driver.getTitle();
		System.out.println(" Title :"+title);
		
		//capture URL of webpage and print
		String Url=driver.getCurrentUrl();
		System.out.println("URL :"+Url);
		
		//capture Source of webpage and print
		
		String Source=driver.getPageSource();
	    System.out.println("SOURCE PAGE :"+Source);
		if (title!=" ") 
		{
			System.out.print("Title is set=");
			System.out.println(title);
			
		}
		else
		{
			System.out.println("Title is not set");
		}
		System.out.println(driver.getCurrentUrl());
		
	}
	
	

	
		
	

}
