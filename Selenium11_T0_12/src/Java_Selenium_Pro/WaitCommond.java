package Java_Selenium_Pro;



import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.base.Stopwatch;

public class WaitCommond {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/ownerreg.php");
		
		WebDriverWait Wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		Stopwatch watch=null;
		try {
			
			 watch=Stopwatch.createStarted();	
		WebElement ele1=Wait.until(ExpectedConditions.visibilityOfElementLocated
				(By.partialLinkText("About  Us")));
			ele1.click();
			
			}
			catch(Exception e)
		    {
				watch.stop();
			  System.out.println(e);
			  System.out.println(watch.elapsed(TimeUnit.SECONDS)+"seconds");
			}
			}

	}


