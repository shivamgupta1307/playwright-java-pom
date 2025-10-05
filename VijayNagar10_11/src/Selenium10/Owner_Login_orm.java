package Selenium10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Owner_Login_orm {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/ownerlogin.php");
		
		driver.findElement(By.name("txtEmail")).sendKeys("nitinjatav@gmail.com");
		Thread.sleep(2000);
		
		driver.findElement(By.name("txtPassword")).sendKeys("12345678");
		Thread.sleep(2000);
		
		driver.findElement(By.name("btnsubmit")).click();
		
		driver.findElement(By.partialLinkText("Home")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.partialLinkText("Add Room")).click();
		Thread.sleep(2000);
		driver.navigate().back();
		
		driver.findElement(By.partialLinkText("View Room")).click();
		Thread.sleep(2000);
		driver.navigate().back();
		
		driver.findElement(By.partialLinkText("Booking")).click();
		driver.navigate().back();
		
		
		
		
		

	}

}
