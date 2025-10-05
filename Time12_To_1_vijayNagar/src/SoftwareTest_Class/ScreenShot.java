package SoftwareTest_Class;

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
		
		System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://commons.apache.org/io/download_io.cgi");
		
	//	TakesScreenshot screen=((TakesScreenshot)driver);
		
		WebElement screen=driver.findElement(By.className("logo-left"));
		
		
		
			File cre=screen.getScreenshotAs(OutputType.FILE);
			
			File des=new File("D:\\Screen5.jpg");//path D drive
			
			FileUtils.copyFile(cre, des);
			
		if(des.createNewFile())
		{
			System.out.println("File Created:-"+des.getName());
			
			
		}
		else
		{
			System.out.println("File alrady Exixts.");
		}
		
		 
		

	}

}
