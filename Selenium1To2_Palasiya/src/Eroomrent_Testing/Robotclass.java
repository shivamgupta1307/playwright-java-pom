package Eroomrent_Testing;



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

public class Robotclass {

	public static void main(String[] args) throws AWTException {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/ownerlogin.php");

		driver.findElement(By.name("txtEmail")).sendKeys("chaudadeeksha@gmail.com");
		driver.findElement(By.name("txtPassword")).sendKeys("dc14116209");
		driver.findElement(By.name("btnsubmit")).click();

		WebElement button = driver.findElement(By.partialLinkText("Add Room"));
		button.click();

		Actions act=new Actions(driver);
		WebElement ele=driver.findElement(By.cssSelector("input[name='file']"));
		act.click(ele).perform();
		
		Robot RB=new Robot();
		RB.delay(2000);
      
		StringSelection aa=new StringSelection("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\testing image\\shivalogo.jpg");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(aa, null);
	
		RB.keyPress(KeyEvent.VK_CONTROL);
		RB.keyPress(KeyEvent.VK_V);
		
		RB.keyRelease(KeyEvent.VK_CONTROL);
		RB.keyRelease(KeyEvent.VK_V);
		
		RB.keyPress(KeyEvent.VK_ENTER);
		RB.keyPress(KeyEvent.VK_ENTER);
		
		
		
		
		
	}

}
