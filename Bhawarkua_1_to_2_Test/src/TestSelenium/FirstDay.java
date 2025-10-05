package TestSelenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstDay {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/");
		
		String Url=driver.getCurrentUrl();
		System.out.println("URL= "+Url);
		
		String Title=driver.getTitle();
		System.out.println("Title= "+Title);
		
		List<WebElement> totallink=driver.findElements(By.tagName("a"));
		System.out.println("TotalLink= "+totallink.size());
		
		String source=driver.getPageSource();
		System.out.println("Source Page="+source);
		
		driver.close();
		driver.quit();
		
		
		
		
	}

}
