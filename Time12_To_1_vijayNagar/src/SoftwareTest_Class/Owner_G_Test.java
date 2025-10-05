package SoftwareTest_Class;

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
import org.openqa.selenium.support.ui.Select;

public class Owner_G_Test {

	public static void main(String[] args) throws InterruptedException, AWTException {
System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://testing.eroomrent.in/");

	
		Actions act=new Actions(driver);
		WebElement ele=driver.findElement(By.partialLinkText("Owner-G"));
		act.moveToElement(ele).build().perform();
	
		Thread.sleep(2000);
		
		driver.findElement(By.linkText("Login Here")).click();
		
	WebElement email=driver.findElement(By.name("txtEmail"));
	 email.sendKeys("gaganpreetkaur190994@gmail.com");
	 WebElement password=driver.findElement(By.name("txtPassword"));
	 password.sendKeys("AGAMSINGH");
	 
	 driver.findElement(By.name("btnsubmit")).click();
	 
	 String Text=driver.findElement(By.partialLinkText("Logout")).getText();
	  // System.out.println(Text.getText());
	 String st="Logout";
	 
	 if(Text.equals(st))
	 {
		 System.out.println("pass");
	 }
	 else
	 {
		 System.out.println("Fail");
	 }
	 
	 driver.findElement(By.linkText("Add Room")).click();
	 
	 
	 WebElement selectLocation=driver.findElement(By.name("ddllocation"));
	 Select dropdown=new Select(selectLocation);
	 dropdown.selectByIndex(1);
	 
	 WebElement selectCategory=driver.findElement(By.name("ddlcat"));
	 Select drop2=new Select(selectCategory);
	 drop2.selectByValue("5");
	 
	 Thread.sleep(2000);
	 
	 Select drop3=new Select(driver.findElement(By.name("ddlsubcat")));
	 drop3.selectByVisibleText("Girls");
	 //input[type="file"]
	
	
	/* 
	 WebElement file=driver.findElement(By.cssSelector("input[type='file']"));
	 
	 file.sendKeys("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\testing image\\shivalogo.jpg");
	 */
	 
	 //Robot Class
	 
	 Actions act5=new Actions(driver);
	 WebElement chooseBtn=driver.findElement(By.name("file"));
	act5.click(chooseBtn).perform();
	
	Robot Rs=new Robot();
	Rs.delay(2000);
	
	StringSelection path=new StringSelection("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\testing image\\shivalogo.jpg");
	
	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(path, null);
	
	Rs.keyPress(KeyEvent.VK_CONTROL);
	Rs.keyPress(KeyEvent.VK_V);
	
	Rs.keyRelease(KeyEvent.VK_CONTROL);
	Rs.keyRelease(KeyEvent.VK_V);
	
	Rs.keyPress(KeyEvent.VK_ENTER);
	Rs.keyPress(KeyEvent.VK_ENTER);
	
	
	}

}
