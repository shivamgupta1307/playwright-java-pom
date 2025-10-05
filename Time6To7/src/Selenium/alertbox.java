package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class alertbox {

	public static void main(String[] args) throws InterruptedException {
System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.shivaconceptsolution.com/backupmain/test3.html");
		
		driver.findElement(By.cssSelector("input[value=\"alert\"]")).click();
		Thread.sleep(2000);
		System.out.println(driver.switchTo().alert().getText());
		driver.switchTo().alert().accept();
		
		
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[value=\"confirm\"]")).click();
		
		Thread.sleep(2000);
		System.out.println(driver.switchTo().alert().getText());
		driver.switchTo().alert().dismiss();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/input[3]")).click();
		
		Thread.sleep(2000);
		System.out.println(driver.switchTo().alert().getText());
	    driver.switchTo().alert().sendKeys("hello");
	    driver.switchTo().alert().accept();
		
		
		
		
		
		 
       
	}

}
