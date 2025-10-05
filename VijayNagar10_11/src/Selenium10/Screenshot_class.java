package Selenium10;


import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshot_class {

	private static final String Output = null;

	public static void main(String[] args) throws IOException {
System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.eroomrent.in/");
		
		
		
	//	TakesScreenshot Screen=((TakesScreenshot)driver);
		
		WebElement Screen=driver.findElement(By.partialLinkText("Contact Us"));
		Screen.click();
		TakesScreenshot Screen1=((TakesScreenshot)driver);
		File src=Screen1.getScreenshotAs(OutputType.FILE);
		
		File ese=new File("D:\\Pavas4.jpg");
		
		FileUtils.copyFile(src, ese);
		
	}

}
