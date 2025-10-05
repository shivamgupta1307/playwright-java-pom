package Selenium10;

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
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://eroomrent.in/ownerlogin.php");
		
		driver.findElement(By.name("txtEmail")).sendKeys("");
		Thread.sleep(2000);
		
		driver.findElement(By.name("txtPassword")).sendKeys("");
		Thread.sleep(2000);
		
		driver.findElement(By.name("btnsubmit")).click();
		
		driver.findElement(By.partialLinkText("Add Room")).click();
		
	WebElement ele=	driver.findElement(By.name("file"));
	
	Actions act=new Actions(driver);
	act.click(ele).build().perform();
	
	
	Robot RB=new Robot();
	RB.delay(2000);
	
	StringSelection ss=new StringSelection("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\testing image\\shivalogo.jpg");
	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss,null);
	
	RB.keyPress(KeyEvent.VK_CONTROL);
	RB.keyPress(KeyEvent.VK_V);
	
	RB.keyRelease(KeyEvent.VK_CONTROL);
	RB.keyRelease(KeyEvent.VK_V);
	
	RB.keyPress(KeyEvent.VK_ENTER);
	RB.keyPress(KeyEvent.VK_ENTER);
	
	
	

	}

}
