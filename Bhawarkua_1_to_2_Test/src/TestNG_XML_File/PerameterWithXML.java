package TestNG_XML_File;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class PerameterWithXML {
	
	
@Test
public void eroomrent(String url,String email,String password)
{
	System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
	
	driver.get(url);
	//https://testing.eroomrent.in/ownerlogin.php
	driver.findElement(By.name("txtEmail")).sendKeys(email);
	driver.findElement(By.name("txtPassword")).sendKeys(password);
	driver.findElement(By.name("btnsubmit")).click();
	driver.quit();
	
	
	
	
}

}
