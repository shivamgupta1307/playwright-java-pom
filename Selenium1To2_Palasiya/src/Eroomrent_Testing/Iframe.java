package Eroomrent_Testing;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframe {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.rediff.com/");
		
		int a=driver.findElements(By.tagName("iframe")).size();
	      System.out.println("Total frame= "+a);
		
	 driver.switchTo().frame("moneyiframe");
		WebElement ele=driver.findElement(By.id("nseindex"));
      System.out.println(ele.getText());
      
     
      
      
	}

}
