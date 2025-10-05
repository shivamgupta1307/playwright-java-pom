package TestSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClass {

	public static void main(String[] args) throws InterruptedException {
	
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demoqa.com/droppable/");
		
	/*	Actions ac=new Actions(driver);
		WebElement ele=driver.findElement(By.partialLinkText("Owner-G"));
		ac.moveToElement(ele).build().perform();
		
		Thread.sleep(2000);
		
		Actions ac1=new Actions(driver);
		WebElement ele1=driver.findElement(By.partialLinkText("Broker-G"));
		ac1.moveToElement(ele1).perform();
		Thread.sleep(2000);
		
		*/
		
		WebElement button=driver.findElement(By.id("droppableExample-tab-accept"));
       	button.click();
		
       	Actions ac2=new Actions(driver);
		WebElement ele1=driver.findElement(By.id("notAcceptable"));
	WebElement ele2=driver.findElement(By.xpath("//*[@id=\"droppable\"]"));
	ac2.dragAndDrop(ele1, ele2).build().perform();
   
		
		
       	
	//Actions act2=new Actions(driver);
	
	}

}
