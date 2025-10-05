package Selenium;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RobotClass {

	public static void main(String[] args) throws InterruptedException, AWTException {
System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.eroomrent.in/ownerlogin.php");

		
		driver.findElement(By.name("txtEmail")).sendKeys("nitinjatav@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.name("txtPassword")).sendKeys("12345678");
		Thread.sleep(1000);
		driver.findElement(By.name("btnsubmit")).click();
		driver.findElement(By.partialLinkText("Add Room")).click();
		
		WebElement ele=driver.findElement(By.xpath("//html/body/div[2]/div/div[2]/center/form/table/tbody/tr[6]/td/input"));
		
		Actions act=new Actions(driver);
		act.moveToElement(ele).click().perform();
		
		Robot Rb=new Robot();
		
		Rb.delay(2000);
		
		 StringSelection aa=new StringSelection("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\testing image\\shivalogo.jpg");
		 Toolkit.getDefaultToolkit().getSystemClipboard().setContents(aa,null);
		 
		 Rb.keyPress(KeyEvent.VK_CONTROL);
		 Rb.keyPress(KeyEvent.VK_V);
		 
		 Rb.keyRelease(KeyEvent.VK_CONTROL);
		 Rb.keyRelease(KeyEvent.VK_V);
		 
		 Rb.keyPress(KeyEvent.VK_ENTER);
		 Rb.keyPress(KeyEvent.VK_ENTER);
		

	}

}
