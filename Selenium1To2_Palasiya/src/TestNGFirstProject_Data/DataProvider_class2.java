package TestNGFirstProject_Data;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider_class2 {
	
	@Test(dataProvider="getdata")
	public void catchData(String email,String password)
	{
	    System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
	    WebDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	    driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
	    driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
	    
	    driver.findElement(By.partialLinkText("My Account")).click();
	    driver.findElement(By.partialLinkText("Login")).click();
	    
	    driver.findElement(By.name("email")).sendKeys(email);
	    driver.findElement(By.name("password")).sendKeys(password);
	    driver.findElement(By.cssSelector("input[value='Login']")).click();
	    
	}
	
	
	@DataProvider

	public Object getdata()
			{
		Object data[][]= {{"shivamgupta1307@gmail.com","shivam@987"},
				         {"shivamgupta1307@gmail.com","shivam@987"},
				         {"shivamgupta1307@gmail.com","shivam@987"},
				         {"shivamgupta1307@gmail.com","shivam@987"}};
		
		    
		
		
				return data;
	
			}

}
