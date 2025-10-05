package Selenium10;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Open_New_Tab {

	public static void main(String[] args) {
		
	WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.eroomrent.in/");
		System.out.println("First page="+driver.getTitle());
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.postman.com/");
		System.out.println("Second page="+driver.getTitle());
		
		Set<String> Window=driver.getWindowHandles();
		List<String>handles=new ArrayList<String>();
		handles.addAll(Window);
		driver.close();
		
		
		

	}

}
