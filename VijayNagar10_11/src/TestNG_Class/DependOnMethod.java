package TestNG_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.*;

public class DependOnMethod {
	public static WebDriver driver;

	@BeforeClass
	public void GettingWebPage() {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/");

	}

	@Test(priority = 1)
	public void MouseOver() {
		Actions act = new Actions(driver);
		WebElement ele = driver.findElement(By.partialLinkText("Owner-G"));
		act.moveToElement(ele).perform();

	}

	@Test(priority = 2, dependsOnMethods = "MouseOver", alwaysRun = true)
	public void HomeClick() {
		WebElement ele2 = driver.findElement(By.partialLinkText("FAQ"));
		ele2.click();
		Assert.fail("Fail");
	}

	@Test(priority = 3, dependsOnMethods = { "MouseOver", "HomeClick" }, alwaysRun = true)
	public void Aboutusclick() {

		WebElement ele1 = driver.findElement(By.partialLinkText("Home"));
		ele1.click();
	}

	@AfterClass
	public void logoutpage() {
		driver.quit();
	}

}
