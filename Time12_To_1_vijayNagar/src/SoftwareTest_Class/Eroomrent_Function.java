package SoftwareTest_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Eroomrent_Function {

	public static void main(String[] args) {
System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://testing.eroomrent.in/");
		
		
	WebElement ele=	driver.findElement(By.partialLinkText("FAQ"));
	   ele.click();
		
		driver.findElement(By.partialLinkText("Contact Us")).click();
		
		driver.findElement(By.partialLinkText("About Us")).click();
		
		driver.findElement(By.className("img-fluid")).click();
		
		
		driver.get("https://testing.eroomrent.in/ownerreg.php");
		
		WebElement ele1=driver.findElement(By.name("txtfname"));
		ele1.sendKeys("pavas");
		
		driver.findElement(By.id("txtmobile1")).sendKeys("7566818809");
		
	}

}
