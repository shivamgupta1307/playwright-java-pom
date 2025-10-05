package TestNGFirstProject_Data;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class DependsOnMethods {

	public WebDriver driver;

	@BeforeClass
	public void setup() {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		driver = new ChromeDriver();

		driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}

	@Test(priority = 1)
	public void loginpage() {

		driver.findElement(By.cssSelector("a[title='My Account']")).click();
		driver.findElement(By.partialLinkText("Register")).click();

		Assert.fail("This is fail");

	}

	@Test(priority = 2, dependsOnMethods = "loginpage", alwaysRun = true)
	public void fillregisterpage() {
		driver.findElement(By.name("firstname")).sendKeys("shivam");
		driver.findElement(By.name("lastname")).sendKeys("gupta");

	}

	@Test(priority = 3, dependsOnMethods = { "loginpage", "fillregisterpage" }, alwaysRun = true)
	public void fillregisterpage2() {
		driver.findElement(By.name("email")).sendKeys("shivamgupta1307@gmail.com");
		driver.findElement(By.name("telephone")).sendKeys("7566818809");
	}

	@AfterClass
	public void logoutTab() throws InterruptedException {
		Thread.sleep(6000);
		driver.close();
	}

}
