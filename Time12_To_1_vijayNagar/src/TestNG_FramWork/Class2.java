package TestNG_FramWork;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

public class Class2 {
	WebDriver driver;

	@BeforeTest
	public void setup() {
System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://eroomrent.in/");

	}
	@Test
	public void functionTestHeader() {
		driver.findElement(By.partialLinkText("FAQ")).click();
		driver.navigate().back();
		driver.findElement(By.partialLinkText("Contact Us")).click();
		driver.navigate().back();
		driver.findElement(By.partialLinkText("About Us"));
		driver.findElement(By.partialLinkText("Home"));
}
	@Test
	public void functionTestFooter()
	{
		driver.findElement(By.partialLinkText("Terms & Condition")).click();
		driver.navigate().back();
		driver.findElement(By.partialLinkText("Contact us")).click();
		driver.navigate().back();
		
	}
	
	@Test
	public void owner_G() 
	{
		Actions act=new Actions(driver);
		WebElement ele=driver.findElement(By.partialLinkText("Owner-G"));
		act.moveToElement(ele).build().perform();

       WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	WebElement test=wait.until(ExpectedConditions.visibilityOfElementLocated
			(By.partialLinkText("Register Here")));
	
	test.click();
		
	}
	
	@AfterTest
	public void closewindow() {
		
		//driver.close();
		driver.quit();

	}

}
