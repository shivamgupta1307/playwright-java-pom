package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Shivaconcept {

	public static void main(String[] args) {

    System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
    WebDriver driver=new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://www.shivaconceptsolution.com/");
  /*  driver.findElement(By.partialLinkText("Home")).click();
    driver.findElement(By.partialLinkText("About us")).click();
    driver.navigate().back();
    driver.findElement(By.partialLinkText("Courses")).click();
    
    driver.navigate().back();
    
    driver.findElement(By.partialLinkText("Placements")).click();
   driver.navigate().back();
   driver.findElement(By.partialLinkText("College")).click();
   driver.navigate().back();
   driver.findElement(By.partialLinkText("Franchise")).click();
   driver.navigate().back();
   
   driver.findElement(By.id("navbarDropdown1")).click();  
   
   driver.findElement(By.partialLinkText("Corporate courses")).click();
   driver.navigate().back();
   */
   List<WebElement>ele=driver.findElements(By.tagName("a"));
   System.out.println("Total Link="+ele.size());
   
   WebElement Header=driver.findElement(By.cssSelector("class=\"navbar\""));
   int a=Header.findElements(By.tagName("a")).size();
   System.out.println("Total Link="+a);
   WebElement Footer=driver.findElement(By.tagName("footer"));
   int b=Footer.findElements(By.tagName("a")).size();
   System.out.println("footer Link="+b);
	
	}

}
