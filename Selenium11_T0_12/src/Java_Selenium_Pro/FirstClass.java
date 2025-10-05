package Java_Selenium_Pro;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstClass {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.eroomrent.in/");
		
		String Title=driver.getTitle();
		System.out.println(Title);
		
		System.out.println("URL="+driver.getCurrentUrl());
		
		String Page=driver.getPageSource();
		System.out.println("SourcePage="+Page);
		
		
		

	}

}
