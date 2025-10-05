package Bhawarkua_TestNG;

import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import com.beust.jcommander.Parameter;

public class Eroomrent_Perameter {
	
	

@Test
@Parameters({"url", "email", "password"})

public void eroomrent(@Optional("https://testing.eroomrent.in/ownerlogin.php")String url,String email,String password)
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
