package Selenium;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.base.Stopwatch;

public class Implicit_wait {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		//Implicit wait 
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		//Explicit wait
	      WebDriverWait Wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		Stopwatch watch=null;
		try {
			
	 watch=Stopwatch.createStarted();
	 
	 driver.findElement(By.partialLinkText("Log in")).click();
	 
	 
	 WebElement element=Wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText("Sign Up")));
		element.click();
	
		
		
		}
		catch(Exception e) {
			
			watch.stop();
			System.out.println(e);
			System.out.println(watch.elapsed(TimeUnit.SECONDS)+"seconds");
			
		}
		
   //		driver.close();

	}

}
