package Java_Selenium_Pro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actions_Class {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.driver.chrome", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in");
		
	WebElement ele=	driver.findElement(By.partialLinkText("Owner-G"));
	
	Actions act=new Actions(driver);
	Thread.sleep(2000);
	act.moveToElement(ele).build().perform();
	
	WebElement ele2=driver.findElement(By.partialLinkText("Register Here"));
	Actions act2=new Actions(driver);
	act2.click(ele2).perform();
	
	WebElement ele1=driver.findElement(By.partialLinkText("Broker-G"));
	Actions act1=new Actions(driver);
	Thread.sleep(2000);
	act1.moveToElement(ele1).perform();
	
	
	
	
		
	}

}
