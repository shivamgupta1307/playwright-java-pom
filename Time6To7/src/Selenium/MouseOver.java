package Selenium;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOver {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://eroomrent.in");
		Thread.sleep(1000);
		WebElement ele=driver.findElement(By.partialLinkText("Rent"));
		
		Actions act=new Actions(driver);
		act.moveToElement(ele).perform();
		Thread.sleep(1000);
		
		WebElement ele1=driver.findElement(By.partialLinkText("Broker-G"));
		Actions act1=new Actions(driver);
		act1.moveToElement(ele1).perform();		
		
		

	}

	
	

}
