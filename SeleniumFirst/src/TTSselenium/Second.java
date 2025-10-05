package TTSselenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Second {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.eroomrent.in/");
		
	/*	String title= driver.getTitle();
		System.out.println("Title="+title);
		
		String Url=driver.getCurrentUrl();
		System.out.println("Url="+Url);
		
		String Source=driver.getPageSource();
		System.out.println("Source="+Source);
		*/
		List<WebElement> link=driver.findElements(By.tagName("a"));
		System.out.println("Total Link="+link.size());
		

	}

}
