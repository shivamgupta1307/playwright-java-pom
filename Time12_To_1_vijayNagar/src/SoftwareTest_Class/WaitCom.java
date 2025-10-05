package SoftwareTest_Class;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.base.Stopwatch;

public class WaitCom {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Stopwatch watch = null;

		try {

			watch = Stopwatch.createStarted();
			WebElement ele = driver.findElement(By.partialLinkText("Log in"));
			ele.click();
			driver.navigate().back();
			WebElement ele2=driver.findElement(By.partialLinkText("Sign Up"));
			ele2.click();

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println(watch.elapsed(TimeUnit.SECONDS) + "seconds");
		}

	}

}
