package TestSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag_And_Drop {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/droppable/");
		
		Actions act=new Actions(driver);
	WebElement ele=	driver.findElement(By.id("droppableExample-tab-accept"));
	ele.click();
		
	act.click(ele).build().perform();
	
	Actions act2=new Actions(driver);
	WebElement from=driver.findElement(By.cssSelector("div[id=\"acceptable\"]"));
	
	WebElement to=driver.findElement(By.xpath("//div[@id='acceptDropContainer']/div[2]"));
	
	act2.dragAndDrop(from, to).build().perform();
		
	
	
	Actions act3=new Actions(driver);
	WebElement dada=driver.findElement(By.id("notAcceptable"));
	WebElement des=driver.findElement(By.xpath("//div[@id='acceptDropContainer']/div[2]"));
    act3.dragAndDrop(dada, des).perform();	

	}

}
