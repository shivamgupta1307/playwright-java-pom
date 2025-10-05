package SoftwareTest_Class;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Open_new_tab {

	public static void main(String[] args) {
		 
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();

		   driver.manage().window().maximize();
		   driver.get("https://www.facebook.com/");
		  
		   System.out.println("First Tab " + driver.getTitle());
		   
		   driver.switchTo().newWindow(WindowType.TAB);
		   driver.get("https://eroomrent.in/");
		   System.out.println("Second Tab " + driver.getTitle());
		   
		   Set<String>window=driver.getWindowHandles();
		   List<String>handle=new ArrayList<String>();
		   
		   handle.addAll(window);
		  // driver.close();
		   driver.quit();
		
	}

}
