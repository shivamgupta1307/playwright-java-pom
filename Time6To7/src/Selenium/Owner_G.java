package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Owner_G {

	public static void main(String[] args) throws InterruptedException {
System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.eroomrent.in/ownerreg.php");
		
		
		
		driver.findElement(By.name("txtfname")).sendKeys("Shivam Gupta");
		Thread.sleep(1000);
		driver.findElement(By.id("txtmobile1")).sendKeys("7566818809");
		Thread.sleep(1000);
		driver.findElement(By.name("txtPassword")).sendKeys("ShiOMKAKA@125");
		Thread.sleep(1000);
		driver.findElement(By.id("txtcpass")).sendKeys("ShiOMKAKA@125");
		Thread.sleep(1000);
		driver.findElement(By.name("txtEmail")).sendKeys("Shivamgupta1307@gmail.com");
		Thread.sleep(1000);
		//driver.findElement(By.name("btnsubmit")).click();
		
		driver.navigate().to("https://www.eroomrent.in/ownerlogin.php");
		
		driver.findElement(By.name("txtEmail")).sendKeys("nitinjatav@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.name("txtPassword")).sendKeys("12345678");
		Thread.sleep(1000);
		driver.findElement(By.name("btnsubmit")).click();
		driver.findElement(By.partialLinkText("Add Room")).click();
		
		WebElement element=driver.findElement(By.name("ddllocation"));
		Select drop=new Select(element);
		drop.selectByVisibleText("Old Palasia");
		//drop.selectByIndex(5);
		Thread.sleep(1000);
		WebElement element1=driver.findElement(By.id("ddlcat"));
		
		Select drop1=new Select(element1);
		drop1.selectByValue("2");
		Thread.sleep(1000);
WebElement element2=driver.findElement(By.id("subcat"));
		
		Select drop2=new Select(element2);
		drop2.selectByIndex(2);
		Thread.sleep(1000);
		WebElement ele=driver.findElement(By.name("file"));
		ele.sendKeys("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\testing image\\shivalogo.jpg");
		
		
    // driver.close();
     }

}
