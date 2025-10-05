package ShivamGupta;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenList {

	public static void main(String[] args) {
		System.setProperty("webdriver.crome.driver","cromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
     driver.get("https://www.shivatutorials.com/");
     
     List<WebElement> link = driver.findElements(By.tagName("a"));
     System.out.println("Total link on page:"+link.size());
     
     for(WebElement s2:link)
     {
      System.out.println(s2.getAttribute("href"));
	
	
     }
	
	}
	}
	


