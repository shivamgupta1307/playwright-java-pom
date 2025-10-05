package ShivamGupta;




import java.time.Duration;
//import java.util.Arrays;

//import java.util.List;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.base.Stopwatch;

public class Implicit {

	
	public static void main(String[] args) throws InterruptedException {

      System.setProperty("webdriver.chrome.driver", "C://chromedriver.exe");
     
	  WebDriver driver=new ChromeDriver();
      
	  driver.manage().window().maximize();
	  
	 driver. get ("https://sellglobal.ebay.in/");
	
	 //implicit wait of 10second 
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	 Stopwatch watch =null;
	 try {
           watch=Stopwatch.createStarted();
           driver.findElement(By.linkText("START SELLING ")).click();      	
    
	 }
	 catch(Exception e)
	 {
	    watch.stop();
	    System.out.println(e);
	    System.out.println(watch.elapsed(TimeUnit.SECONDS)+"seconds");
	 }  
	}
	 }


	

	



