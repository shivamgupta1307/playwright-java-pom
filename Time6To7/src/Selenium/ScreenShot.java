package Selenium;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class ScreenShot {
	public static void main(String[] args)throws Exception
	{
     System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/");
     
	//	TakesScreenshot Screen=((TakesScreenshot)driver);
	
		
		WebElement Screen=driver.findElement(By.xpath("/html/body/nav"));
		
		File Sfile=Screen.getScreenshotAs(OutputType.FILE);
		 
		 File dive=new File("D:\\SctionScreen12.png");
		 
		 FileUtils.copyFile(Sfile,dive);
		 
		 
	}

}
