package Eroomrent_Testing;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenNewWindow_Tab {

	public static void main(String[] args) {
System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/");
		System.out.println("First Tab= "+driver.getTitle());
		
		
	//	driver.switchTo().newWindow(WindowType.TAB);
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.shivatutorials.com/");
		System.out.println("Second Tab= "+driver.getTitle());
		
		Set<String> windowHandles=driver.getWindowHandles();
		List<String> handle=new ArrayList<String>();
		 
		handle.addAll(windowHandles);
		driver.quit();
		
	}

}
