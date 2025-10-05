package TestData;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PageFill3Class {

	public static void main(String[] args) throws InterruptedException {
System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		//Launch Eroomrent webpage
		
		driver.get("https://www.eroomrent.in/ownerreg.php");
		
		driver.findElement(By.id("txtfname")).sendKeys("Shivam gupta");
		Thread.sleep(1000);
		
		driver.findElement(By.name("txtmobile1")).sendKeys("7566818809");
		Thread.sleep(1000);
		driver.findElement(By.name("txtPassword")).sendKeys("Shiv@456@");
		
		Thread.sleep(1000);
		driver.navigate().to("https://www.eroomrent.in/ownerlogin.php");
		
		driver.findElement(By.cssSelector("input[type=email]")).sendKeys("priyapandeyce@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input[type=password]")).sendKeys("Priyashukla");

		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input[type=submit]")).click();	}

}
