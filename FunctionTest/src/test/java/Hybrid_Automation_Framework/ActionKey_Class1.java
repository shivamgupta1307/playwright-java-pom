package Hybrid_Automation_Framework;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActionKey_Class1 {

	public static WebDriver driver;

	public static void openBrowser() {
		driver = new ChromeDriver();

	}

	public static void navigate(String url) {
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get(url);
	}

	public static void clickSignin() {
		WebElement sighin=driver.findElement(By.partialLinkText("Sign in"));
		sighin.click();
	}

	public static void inputUsername(String emailID) {
		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys(emailID);
	}

	public static void inputPass(String passwd) {
		WebElement email = driver.findElement(By.id("passwd"));
		email.sendKeys(passwd);
	}

	public static void inputNext() {
		driver.findElement(By.id("SubmitLogin")).click();
	}

	public static void InputLogout() {
		driver.findElement(By.partialLinkText("Sign out")).click();
	}

}
