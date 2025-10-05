package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstClass {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.eroomrent.in/");
		
		String Title=driver.getTitle();
		System.out.println("Title="+Title);
		
		String Url=driver.getCurrentUrl();
		System.out.println("URL="+Url);
		
		String source=driver.getPageSource();
		System.out.println("Page source="+source);
		
		List<WebElement> Links=driver.findElements(By.tagName("a"));
		
		System.out.println("Total Link="+Links.size());
		
		WebElement header=driver.findElement(By.tagName("nav"));
		int c=header.findElements(By.tagName("a")).size();
		System.out.println("Header Link="+c);
	}

}
