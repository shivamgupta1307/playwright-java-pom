package TestNG_FramWork;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameter_Data {
	
	public WebDriver driver;

	@Test
	@Parameters({"URL","email" ,"password"})
	public void parameter(String URL,String email,String password)
	{
		System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		 driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		driver.manage().timeouts().pageLoadTimeout(10,TimeUnit.SECONDS);
		driver.get(URL);
		driver.findElement(By.partialLinkText("My Account")).click();
		driver.findElement(By.partialLinkText("Login")).click();
		driver.findElement(By.name("email")).sendKeys(email);
		driver.findElement(By.id("input-password")).sendKeys(password);
		driver.findElement(By.cssSelector("input[value=\"Login\"]")).click();
		
	}

}
