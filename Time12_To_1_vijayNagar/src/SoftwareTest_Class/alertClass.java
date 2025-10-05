package SoftwareTest_Class;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.base.Stopwatch;

import dev.failsafe.Timeout;

public class alertClass {
	
	
	public static void main (String args[]) 
	{
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shivaconceptsolution.com/backupmain/test3.html");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		Stopwatch watch=null;
		try {
			
			watch=Stopwatch.createStarted();
		
	WebElement alert=driver.findElement(By.cssSelector("input[value='alert']"));
	alert.click();
	
	System.out.println(driver.switchTo().alert().getText());
	driver.switchTo().alert().accept();
	

	WebElement confirm=driver.findElement(By.cssSelector("input[value='confirm']"));
	confirm.click();
	
	System.out.println(driver.switchTo().alert().getText());
	driver.switchTo().alert().dismiss();
	
	//prompt

	
	WebElement prompt=driver.findElement(By.cssSelector("input[value='prompt']"));
	prompt.click();
	
	String st=driver.switchTo().alert().getText();
	System.out.println(st);
	
	driver.switchTo().alert().sendKeys("java");
	driver.switchTo().alert().accept();
		}catch(Exception e)
		{
			e.printStackTrace();
			System.out.println(watch.elapsed(TimeUnit.SECONDS)+"seconds");
		}
	
	}

}
