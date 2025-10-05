package TestSelenium;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.base.Stopwatch;

public class Implicit_wait {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.eroomrent.in/ownerreg.php");
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		Stopwatch watch=null;
	   
		try{
			watch=Stopwatch.createStarted();
			
		WebElement ele=	driver.findElement(By.name("txtfname"));
		ele.sendKeys("Sumit");
			
		WebElement ele1=	driver.findElement(By.name("txtmobile1"));
		ele1.sendKeys("9993995789");
			
		WebElement button=driver.findElement(By.partialLinkText(" FAQ "));
		button.click();	
		}
		catch(Exception e)
		{
			watch.stop();
			System.out.println(e);
			System.out.println(watch.elapsed(TimeUnit.SECONDS)+"seconds");
		}

	}

}
