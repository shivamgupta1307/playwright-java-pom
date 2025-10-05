package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionOrAlert {

	public static void main(String[] args) throws InterruptedException {
System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
        
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
	/*	driver.get("https://www.eroomrent.in/");
		
	WebElement ele=	driver.findElement(By.partialLinkText("Owner-G"));
		
		Actions art=new Actions(driver);
		art.moveToElement(ele).perform();
		System.out.println("pass Owner-G="+ele);
		
		Thread.sleep(2000);
		
        WebElement ele1=driver.findElement(By.partialLinkText("Broker-G"));
		
		Actions art1=new Actions(driver);
		art1.moveToElement(ele1).perform();
		System.out.println("Pass Broker-G"+ele1);
		Thread.sleep(2000);
		
		WebElement click=driver.findElement(By.partialLinkText("Register Here"));
		Actions obj=new Actions(driver);
		obj.click(click).build().perform();
		
		driver.navigate().to("https://demoqa.com/droppable/");
		
		WebElement from=driver.findElement(By.id("draggable"));
		WebElement to=driver.findElement(By.id("droppable"));
		
		Actions neha=new Actions(driver);
		neha.dragAndDrop(from, to).build().perform();
		System.out.println(neha);
	*/
		
		
		
		
		
	}

}
