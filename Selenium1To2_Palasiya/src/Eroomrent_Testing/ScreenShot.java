package Eroomrent_Testing;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenShot {

public static void main(String[] args) throws IOException {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/");
		//created full screenshot
		TakesScreenshot screen=((TakesScreenshot)driver);
		
		File obje=screen.getScreenshotAs(OutputType.FILE);
		
		File des= new File("D:\\TestScreenShotFAQ.jpg");
		
		FileUtils.copyFile(obje, des);
		
		//created Section by screenshot
		/*WebElement ele=driver.findElement(By.partialLinkText("FAQ"));
File obje=screen.getScreenshotAs(OutputType.FILE);
		
		File des= new File("D:\\TestScreenShotFAQ.jpg");
		
		FileUtils.copyFile(obje, des);
		*/
	}

}
