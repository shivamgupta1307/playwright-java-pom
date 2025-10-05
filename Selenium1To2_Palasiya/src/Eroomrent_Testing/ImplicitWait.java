package Eroomrent_Testing;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.base.Stopwatch;

public class ImplicitWait {

	public static void main(String[] args) {
	
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		  WebDriver driver=new ChromeDriver();
		  
		  driver.manage().window().maximize();
		  driver.get("https://www.eroomrent.in/");
		  
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  
		  Stopwatch watch =null;
		  
		  try
		  {
			   
			  watch=Stopwatch.createStarted();
			  WebElement ele1=driver.findElement(By.partialLinkText("FAQ"));
			  ele1.click();
			  
			  WebElement ele2=driver.findElement(By.partialLinkText("Contact  Us"));
			  ele2.click();
			  
			  
		  }
		  catch(Exception e)
		  {
			  watch.stop();
			  
			  System.out.println(e.getMessage());
			  System.out.println(watch.elapsed(TimeUnit.SECONDS)+"seconds");
			  
		  }
		  
		

	}

}
