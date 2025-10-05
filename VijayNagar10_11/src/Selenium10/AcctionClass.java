package Selenium10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AcctionClass {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/droppable/");
		
		
	/*	WebElement ele1=driver.findElement(By.linkText("About Us"));
		Actions act1=new Actions(driver);
		act1.click(ele1).build().perform();	
	   
	WebElement ele=	driver.findElement(By.partialLinkText("Contact Us"));
	Actions act= new Actions(driver);
	act.click(ele).build().perform();
	
	
	
	Thread.sleep(2000);
	WebElement ele2=driver.findElement(By.linkText("Owner-G"));
	Actions act2=new Actions(driver);
	act2.moveToElement(ele2).perform();
	Thread.sleep(2000);
	WebElement ele3=driver.findElement(By.linkText("Broker-G"));
	Actions act3=new Actions(driver);
	act3.moveToElement(ele3).perform();
	
	*/
		
		WebElement from=driver.findElement(By.id("draggable"));
		
		WebElement to=driver.findElement(By.id("droppable"));
		Actions act=new Actions(driver);
		act.dragAndDrop(from, to).build().perform();
	

	}

}
