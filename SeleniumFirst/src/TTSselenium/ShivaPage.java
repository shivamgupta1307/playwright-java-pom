package TTSselenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShivaPage {

	public static void main(String[] args) {
		WebDriver driver ;

		//Setting system properties of ChromeDriver 
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");

		//Creating an object of ChromeDriver
		driver  = new ChromeDriver();

		//launching the specified URL 
		driver.get("https://www.shivaconceptsolution.com/backupmain/test.html");
		
		
		//System.out.print(driver.getCurrentUrl());
		//driver.quit();
		driver.findElement(By.id("txt1")).sendKeys("Shivam");
		
		driver.findElement(By.name("txt2")).sendKeys("Shiv@1234");
		
		driver.findElement(By.name("txt3")).sendKeys("shivam@gmail.com");
		
  		driver.findElement(By.cssSelector("date")).sendKeys("13-07-1994");
	
	}

}
