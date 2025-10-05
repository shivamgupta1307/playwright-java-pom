package Selenium10;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollClass {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://eroomrent.in/");
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("window.scrollBy(0,5000)");

		// find the Element of scrollbuttom/down
		WebElement ele = driver.findElement(By.xpath("//div[@class=\"col-6 col-sm-4 offset-sm-2 col-lg-2 offset-lg-0 mb-4\"]/p"));
		js.executeScript("arguments[0].scrollIntoView();", ele);

		// js.executeScript("window.scrollBy(0,5000)");
       
		driver.navigate().to("https://www.postman.com/downloads/");
		 WebElement ele1=driver.findElement(By.id("windows-installation"));
		
		 js.executeScript("arguments[0].scrollIntoView();",ele1);
		 
		 
		 

	}

}
