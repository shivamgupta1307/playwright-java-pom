package Selenium;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewWindow {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com/");
		System.out.println("First Page="+driver.getTitle());
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.eroomrent.in/");
		System.out.println(" Second tab="+driver.getTitle());
		
		Set<String> windowHandles=driver.getWindowHandles();
		List<String> handles=new ArrayList<String>();
		handles.addAll(windowHandles);
		driver.close();
		
		
	}

}
