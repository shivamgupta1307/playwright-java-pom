package Java_Selenium_Pro;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TakesScreenshot_Class {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		System.setProperty("webdriver.driver.chrome", "C:\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.facebook.com/");
		
		TakesScreenshot Screen=((TakesScreenshot)driver);
		
		File Screenshot=Screen.getScreenshotAs(OutputType.FILE);
		
		File des=new File("D:\\Deepak.jpg");
		
		FileUtils.copyFile(Screenshot, des);
		
		Thread.sleep(2000);
		
		WebElement Ele= driver.findElement(By.tagName("form"));
		File ele1=Ele.getScreenshotAs(OutputType.FILE);
		File Data=new File("D:\\LoginPageFacebook.jpg");
		FileUtils.copyFile(ele1, Data);
		
		

	}

}
