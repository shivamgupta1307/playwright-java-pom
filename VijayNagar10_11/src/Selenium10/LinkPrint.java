package Selenium10;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkPrint {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/");
		
		List<WebElement> ele=driver.findElements(By.tagName("a"));
		System.out.println("Total Link="+ele.size());
		for(WebElement s1: ele)
		{
			System.out.println("Print Link="+s1.getText());
			System.out.println("Print Link="+s1.getAttribute("href"));
		}
        		
	}

}
