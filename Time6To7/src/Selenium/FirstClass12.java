package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstClass12 {

	public static void main(String[] args)throws InterruptedException  {
System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.calculator.net/");
		
		
		JavascriptExecutor js=(JavascriptExecutor )driver;
		try 
		{
		  Thread.sleep(3000);
		  
		}
		catch (InterruptedException e) 
		{
			e.printStackTrace();
		}
	//	js.executeScript("window.scrollBy(0,1000)");
	 //	WebElement element=driver.findElement(By.partialLinkText("BMI Calculator"));
       //js.executeScript("arguments[0].scrollIntoView();",element);
		//js.executeAsyncScript("window.scroll(0,document.body.scrollHeight)");
		
		//WebElement Element=driver.findElement(By.id(""));
		//js.executeScript("arguments[0].scrollIntoView()",Element);
	
	}

}
