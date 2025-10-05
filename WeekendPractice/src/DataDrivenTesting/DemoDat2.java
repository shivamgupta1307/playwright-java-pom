package DataDrivenTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoDat2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("http://aigadmin.dollopinfotech.com/");

		WebElement Button = driver.findElement(By.cssSelector("button[class='btn btn_primary fs-15 fw-600 w-100 m-0']"));
		
		Button.click();

		WebElement ForgotButton = driver.findElement(By.xpath("Forgot password?"));
		Thread.sleep(2000);
		ForgotButton.click();

	}

}
