package SoftwareTest_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;

public class ScrollWindow {

	public static void main(String[] args) {
		WebDriver driver;
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testing.eroomrent.in");
		JavascriptExecutor js=(JavascriptExecutor)driver;
	// js.executeScript("window.scrollBy(0,2500)");
	
		WebElement ele=driver.findElement(By.partialLinkText("PG"));
		
		js.executeScript("arguments[0].scrollIntoView();",ele);
	
	}

}
