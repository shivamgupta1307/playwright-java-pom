package goldflake;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;

public class SarchRoom {
	WebDriver driver;
	@BeforeMethod
       public void TestBeforeMethod() {
	   driver = new ChromeDriver();
	     driver.get("https://www.eroomrent.in/");
  
  }
  @Test(priority=1)
     public void search() throws InterruptedException
 {
	WebElement drop1=driver.findElement(By.xpath("//option[@value='1']"));
	drop1.click();

	 WebElement dro2=driver.findElement(By.xpath("//*[@id=\"subcat\"]/option[2]"));
	 dro2.click();
	 
  
  WebElement loc3=driver.findElement(By.xpath("//*[@id=\"location\"]/option[2]"));
	 loc3.click() ;

	  WebElement se3=driver.findElement(By.xpath("//html/body/section[1]/div/div/div[1]/div/form/div[2]/div[3]/input"));
		 se3.click() ;

	  WebElement clic3=driver.findElement(By.xpath("//html/body/div[1]/div/div[2]/div/div[2]/a"));
		 clic3.click() ; 
		 
		 
		
  
  /*@Test(priority=2)
  public void sendname()
  {
	 WebElement send=driver.findElement(By.name("txtEmail"));
	 send.sendKeys("ramji1307@gmail.com");
  }*/
  
	  
 } 
  
  
}
