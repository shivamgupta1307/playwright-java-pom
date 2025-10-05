package TestSelenium;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenShort {

	public static void main(String[] args) throws IOException {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.eroomrent.in/");
		//
		//TakesScreenshot screen=((TakesScreenshot)driver);
		
	WebElement ele5=driver.findElement(By.tagName("nav"));
		
		File ele=ele5.getScreenshotAs(OutputType.FILE);
		
		File des=new File("D:\\Sumit9.jpg");
		
		FileUtils.moveFile(ele, des);
		
		
		
		
		
	}

}
