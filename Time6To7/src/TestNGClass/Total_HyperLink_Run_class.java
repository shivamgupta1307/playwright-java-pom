package TestNGClass;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Total_HyperLink_Run_class {
   
	public static void main(String[] args) throws InterruptedException, AWTException {
		
 System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
 WebDriver driver=new ChromeDriver();
 driver.manage().window().maximize();
 driver.get("https://www.eroomrent.in/ownerlogin.php");
 
 Thread.sleep(1000);
	
 WebElement txtemail = driver.findElement(By.name("txtEmail"));

	txtemail.sendKeys("nitinjatav@gmail.com");
	Thread.sleep(1000);
	WebElement txtpass = driver.findElement(By.name("txtPassword"));

	txtpass.sendKeys("12345678");
	Thread.sleep(1000);
	WebElement btn=driver.findElement(By.name("btnsubmit"));

	btn.click(); 
	Thread.sleep(1000);
	driver.findElement(By.partialLinkText("Add Room")).click();
	
	Robot RB=new Robot();
	   RB.delay(2000);
	 StringSelection aa=new StringSelection("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\testing image\\shivalogo.jpg");
	 Toolkit.getDefaultToolkit().getSystemClipboard().setContents(aa,null);

	 RB.keyPress(KeyEvent.VK_CONTROL);
	 RB.keyPress(KeyEvent.VK_V);

	 RB.keyRelease(KeyEvent.VK_CONTROL);
	 RB.keyRelease(KeyEvent.VK_V);

	 RB.keyPress(KeyEvent.VK_ENTER);
	 RB.keyPress(KeyEvent.VK_ENTER);
 
 
 
	}
 
}
