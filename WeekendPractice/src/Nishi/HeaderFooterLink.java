package Nishi;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HeaderFooterLink {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
        WebDriver driver=new ChromeDriver();
       driver.get("https://www.eroomrent.in");
      WebElement header =driver.findElement(By.tagName("nav")); 
      int c=header.findElements(By.tagName("a")).size();
      System.out.println(c);
      WebElement footer = driver.findElement(By.tagName("footer"));
      int c1=footer.findElements(By.tagName("a")).size();
      System.out.println(c1);
      
	}

}
