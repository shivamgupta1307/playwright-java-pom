package Java_Selenium_Pro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TolTip {

	public static void main(String[] args) {
		System.setProperty("webdriver.driver.chrome", "C:\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.facebook.com/");

String TolTip = driver.findElement(By.partialLinkText("Sign Up")).getAttribute("title");

		String Expected = "Sign up for Facebook";

		if (TolTip.equals(Expected))
		{
			System.out.println("Pass");
		}
		else 
		{
			System.out.println("Fail");
		}

	}

}
