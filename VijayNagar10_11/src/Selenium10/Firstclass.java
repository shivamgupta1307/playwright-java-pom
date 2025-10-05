package Selenium10;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Firstclass {

	public static void main(String[] args) {
	 
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://chromedriver.chromium.org/");
		
		String Title=driver.getTitle();
		System.out.println("Page Title="+Title);
		
		System.out.println("Page Url="+driver.getCurrentUrl());
		
	String pagesource=	driver.getPageSource();
	System.out.println(pagesource);
		
		//driver.close();
	}

}
