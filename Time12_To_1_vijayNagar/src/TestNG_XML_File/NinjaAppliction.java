package TestNG_XML_File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class NinjaAppliction {
	
	
	
	@Test
	public void functionTestHeader() {
		
		System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://eroomrent.in/");
		driver.findElement(By.partialLinkText("FAQ")).click();
		driver.navigate().back();
		driver.findElement(By.partialLinkText("Contact Us")).click();
		driver.navigate().back();
		driver.findElement(By.partialLinkText("About Us"));
		driver.findElement(By.partialLinkText("Home"));
}
	
	@Test
	public void functionTestFooter()
	{
		
		System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://eroomrent.in/");
		driver.findElement(By.partialLinkText("Terms & Condition")).click();
		driver.navigate().back();
		driver.findElement(By.partialLinkText("Contact us")).click();
		driver.navigate().back();
		
	}

}
