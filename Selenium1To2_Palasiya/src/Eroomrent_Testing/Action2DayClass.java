package Eroomrent_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Action2DayClass {

	public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
	
	WebDriver driver=new ChromeDriver();
	
	driver.manage().window().maximize();
	
	driver.get("https://www.eroomrent.in/");
	
	Actions act=new Actions(driver);
	
	WebElement ele=driver.findElement(By.partialLinkText("Owner-G"));
	
	act.moveToElement(ele).build().perform();
	
	Actions act1=new Actions(driver);
	
	WebElement ele2=driver.findElement(By.partialLinkText("Broker-G"));
	act1.moveToElement(ele2).perform();

	
	Actions act3=new Actions (driver);
 WebElement ele4=driver.findElement(By.partialLinkText("Register Here"));
         act3.click(ele4).perform();
	
	
	
	

	}

}
