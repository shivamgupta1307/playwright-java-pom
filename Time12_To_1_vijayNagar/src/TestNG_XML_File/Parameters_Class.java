package TestNG_XML_File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameters_Class {
	
	
	@Test
	@Parameters({"URL" ,"email" ,"password"})
	public void parameter(@Optional("https://tutorialsninja.com/demo/index.php?route=common/home")
	String URL,String email,String password)
	{
		System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(URL);
		driver.findElement(By.partialLinkText("My Account")).click();
		driver.findElement(By.partialLinkText("Login")).click();
		driver.findElement(By.name("email")).sendKeys(email);
		driver.findElement(By.id("input-password")).sendKeys(password);
	}

}
