package ShivamGupta;

import java.io.File;
//import java.io.IOException;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenShoot {

//	private static final String FileUtils = null;

	public static void main(String[] args) throws Throwable {

		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
	     
		  WebDriver driver=new ChromeDriver();
	      
		  driver.manage().window().maximize();
		  
			
	      driver.get("https://www.clearcarrental.com/");
	      File scrFile =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	 //   File = new File("D://screenshot.png"));
	      driver.close();

	}

}
