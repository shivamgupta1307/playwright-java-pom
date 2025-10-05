package Eroomrent_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class EroomRent {

	public static void main(String[] args) {
	//nitinjatav@gmail.com
		
System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/");
		
		Actions act=new Actions(driver);
		
		WebElement ele=driver.findElement(By.partialLinkText("Owner-G"));
		act.moveToElement(ele).build().perform();
		
	//	Login Here
		
		Actions act1=new Actions(driver);
		WebElement ele1=driver.findElement(By.partialLinkText("Login Here"));
		act1.click(ele1).perform();
		
		
		driver.findElement(By.name("txtEmail")).sendKeys("nitinjatav@gmail.com");
		driver.findElement(By.name("txtPassword")).sendKeys("12345678");
		
		driver.findElement(By.name("btnsubmit")).click();
		
		driver.findElement(By.partialLinkText("Add Room")).click();
		
		driver.findElement(By.partialLinkText("View Room")).click();
		
		driver.findElement(By.partialLinkText("Logout")).click();
		
		
		

	}

}
