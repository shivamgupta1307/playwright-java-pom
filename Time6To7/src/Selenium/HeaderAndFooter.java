package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HeaderAndFooter {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.eroomrent.in");
		
		driver.manage().window().maximize();
		
	/*	WebElement header=driver.findElement(By.tagName("nav"));
		int c=header.findElements(By.tagName("a")).size();
		System.out.println("Header Link="+c);
		
		WebElement footer=driver.findElement(By.tagName("footer"));
		int c1=footer.findElements(By.tagName("a")).size();
		System.out.println("footer Link="+c1);
	*/
		driver.findElement(By.partialLinkText("FAQ")).click();
		
		driver.navigate().back();
		Thread.sleep(1000);
		
		driver.findElement(By.partialLinkText("Contact Us")).click();
		Thread.sleep(1000);
		driver.findElement(By.partialLinkText("About Us")).click();
		
		
		

	}

}
