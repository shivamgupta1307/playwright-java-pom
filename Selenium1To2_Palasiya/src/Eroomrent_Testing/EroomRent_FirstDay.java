package Eroomrent_Testing;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EroomRent_FirstDay {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		  WebDriver driver=new ChromeDriver();
		  
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/");
		
	List<WebElement>ele=driver.findElements(By.tagName("a"));
	
	System.out.println("TotalLinks= "+ele.size());
	
	
	WebElement ele1=driver.findElement(By.cssSelector("div[id='navFooter']"));
	
	int FooterLink=ele1.findElements(By.tagName("a")).size();
	
	System.out.println("Total FooterLink="+FooterLink);

		
		

	}

}
