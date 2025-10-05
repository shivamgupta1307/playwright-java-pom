package TestSelenium;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewOpenWindow {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.eroomrent.in/");
		System.out.println("First page= "+driver.getTitle());
		
		driver.switchTo().newWindow(WindowType.WINDOW);// TAB
	
		driver.get("https://www.facebook.com/");
		System.out.println("Second page= "+driver.getTitle());
		
		Set<String> handle=driver.getWindowHandles();
		List<String> data=new ArrayList<String>();
		
		
		data.addAll(handle);
		//driver.close();
		
	}

}
