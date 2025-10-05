package Parameterization_using;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class Parameterization {
	public  WebDriver driver;
	@Test
	@Parameters({"Browser","url","email","password"})
	public void EroomRent(String Browser,@Optional("https://www.eroomrent.in/ownerlogin.php")String url,String email,String password)
	{ 
		
		if(Browser.equals("Chrome")) {
		System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		}
		driver =new ChromeDriver();//Browser is an input parameter
		
		driver.get(url);//url is an input parameter
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		driver.manage().timeouts().pageLoadTimeout(10,TimeUnit.SECONDS);
		
		driver.findElement(By.name("txtEmail")).sendKeys(email);//email is an input parameter
        driver.findElement(By.name("txtPassword")).sendKeys(password);//password is an input parameter
        driver.findElement(By.name("btnsubmit")).click();
        
		
		
		
	}

}
