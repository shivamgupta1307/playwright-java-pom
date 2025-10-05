package Java_Selenium_Pro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EroomRent {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.eroomrent.in");
		
		driver.findElement(By.partialLinkText("About Us")).click();
		
		Thread.sleep(3000);
		
		driver.navigate().back();
		
		Thread.sleep(3000);
		
		driver.findElement(By.partialLinkText("Contact Us")).click();
		Thread.sleep(3000);
		
		driver.navigate().back();
		
		driver.findElement(By.partialLinkText("FAQ")).click();
		Thread.sleep(3000);
		
		
		driver.navigate().to("https://www.eroomrent.in/ownerreg.php");
		
		WebElement ele=driver.findElement(By.name("txtfname"));
		ele.sendKeys("Shivam gupta");
		WebElement ele1=driver.findElement(By.id("txtmobile1"));
		ele1.sendKeys("7566818809");
		WebElement ele2=driver.findElement(By.name("txtPassword"));
		ele2.sendKeys("Shiv@#12589");
		
		driver.navigate().to("https://www.eroomrent.in/ownerlogin.php");
		
	WebElement email=	driver.findElement(By.cssSelector("input[type='email']"));
		email.sendKeys("gaganpreetkaur190994@gmail.com");
	WebElement pass=	driver.findElement(By.name("txtPassword"));
	pass.sendKeys("AGAMSINGH");
	
	driver.findElement(By.name("btnsubmit")).click();
	
	driver.findElement(By.partialLinkText("Logout")).click();
		//driver.quit();
		
	}

}
