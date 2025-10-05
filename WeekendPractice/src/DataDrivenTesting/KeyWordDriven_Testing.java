package DataDrivenTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeyWordDriven_Testing {

	public static WebDriver driver;
	
	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		 driver=new ChromeDriver();
        
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/ownerlogin.php");
		
		
		
		

	}
	
	public void loginemail(String email)
	{
		WebElement ele=driver.findElement(By.name("txtEmail"));
		ele.sendKeys(email);
	}
	
	public void loginpassword(String password)
	{
		WebElement ele1=driver.findElement(By.name("txtPassword"));
		ele1.sendKeys();
	}
	
	public void clickbuttion()
	{
		WebElement ele2=driver.findElement(By.name("btnsubmit"));
		ele2.click();
	}
	
	public void logoutbuttion()
	{
		WebElement ele3=driver.findElement(By.partialLinkText("Logout"));
	}

}
