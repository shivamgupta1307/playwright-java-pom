package Java_Selenium_Pro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DropClass {

	public static void main(String[] args) {
		System.setProperty("webdriver.driver.chrome", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/droppable/");
		
		Actions act=new Actions(driver);
		
	WebElement from=	driver.findElement(By.id("draggable"));
		WebElement to=driver.findElement(By.id("droppable"));
		
		act.dragAndDrop(from, to).perform();
	}

}
