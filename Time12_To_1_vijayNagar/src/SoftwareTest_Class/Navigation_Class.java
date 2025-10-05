package SoftwareTest_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigation_Class {

	public static void main(String[] args) throws InterruptedException {
System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://testing.eroomrent.in/");
		
		driver.findElement(By.partialLinkText("FAQ")).click();
		Thread.sleep(3000);
		
		driver.navigate().refresh();
		driver.findElement(By.partialLinkText("Contact Us")).click();
       Thread.sleep(3000);
		
       driver.navigate().back();
       
		driver.navigate().refresh();
		 Thread.sleep(3000);
		driver.navigate().to("https://testing.eroomrent.in/ownerlogin.php");
		
		driver.findElement(By.name("txtEmail")).sendKeys("gaganpreetkaur190994@gmail.com");
		
		driver.findElement(By.name("txtPassword")).sendKeys("AGAMSINGH");
		
		driver.findElement(By.name("btnsubmit")).click();
		 Thread.sleep(3000);
		//driver.navigate().back();
	}

}
