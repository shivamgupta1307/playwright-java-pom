package TestNG_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class TestNG_ERoomRent {

	public static WebDriver driver;

	@BeforeTest
	public void GettingHomepage() {
		System.setProperty("webdrivr.chrome.driver", "C:\\chromedriver.exe");
		driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/ownerlogin.php");

	}

	@Test
	public void Loginpage() {
		driver.findElement(By.name("txtEmail")).sendKeys("nitinjatav@gmail.com");
		driver.findElement(By.name("txtPassword")).sendKeys("12345678");
		driver.findElement(By.name("btnsubmit")).click();

	}

	@AfterTest
	public void logout() {
		driver.findElement(By.partialLinkText("Logout")).click();
		// driver.close();
	}

}
