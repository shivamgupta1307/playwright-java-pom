package Java_Selenium_Pro;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.beust.jcommander.Strings;

public class AddroomFil {

	public static void main(String[] args) throws AWTException {
	
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/ownerlogin.php");
		
		driver.findElement(By.name("txtEmail")).sendKeys("gaganpreetkaur190994@gmail.com");
		driver.findElement(By.name("txtPassword")).sendKeys("AGAMSINGH");
		driver.findElement(By.name("btnsubmit")).click();
		
	WebElement But=	driver.findElement(By.partialLinkText("Add Room"));
	     
	  Actions act=new Actions(driver);
	  act.click(But).build().perform();
	/*	
		WebElement ele=driver.findElement(By.id("ddllocation"));
		
		Select sc=new Select(ele);
		
		sc.selectByIndex(5);
		
		List<WebElement>dropdown=sc.getOptions();
		
		for(WebElement e1:dropdown)
		{
			System.out.println(e1.getText());
		}
		
		driver.findElement(By.name("file")).sendKeys("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\testing image\\shivalogo.jpg");
		*/
	  Actions act1=new Actions(driver);
	  WebElement aa=driver.findElement(By.name("file"));
	  
	  act1.click(aa).perform();
	  
	  Robot Rb=new Robot();
	  Rb.delay(2000);
	  
	  StringSelection ss=new StringSelection("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\testing image\\shivalogo.jpg");
	  
	  Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
	  
	  Rb.keyPress(KeyEvent.VK_CONTROL);
	  Rb.keyPress(KeyEvent.VK_V);
	  
	  Rb.keyRelease(KeyEvent.VK_CONTROL);
	  Rb.keyRelease(KeyEvent.VK_V);
	  
	  Rb.keyPress(KeyEvent.VK_ENTER);
	  Rb.keyPress(KeyEvent.VK_ENTER);
	  
	  
	}

}
