package Eroomrent_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavegateClass {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in");

		driver.findElement(By.partialLinkText("FAQ")).click();
		driver.navigate().back();
		driver.navigate().refresh();

		driver.findElement(By.partialLinkText("Contact Us")).click();
		driver.navigate().back();
		driver.navigate().refresh();

		driver.findElement(By.partialLinkText("Home")).click();
		driver.navigate().refresh();

		driver.findElement(By.partialLinkText("About Us")).click();
		driver.navigate().back();
		driver.navigate().refresh();

		driver.navigate().to("https://www.eroomrent.in/ownerreg.php"); 

	}

}
