package Java_Selenium_Pro;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowClass {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.driver.chrome", "C:\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.facebook.com/");
		System.out.println("Firas Page" +driver.getTitle());
		driver.findElement(By.name("email")).sendKeys("Shivam@gmail.com");
		driver.findElement(By.name("pass")).sendKeys("sgupta");
		
		
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://demo.guru99.com/test/social-icon.html");
		System.out.println("Second Page"+driver.getTitle());
		Thread.sleep(2000);
		driver.findElement(By.xpath("//table[@width=\"60%\"]/tbody/tr/td[1]/a[2]")).click();
		
		
		Set <String> handle=driver.getWindowHandles();
		List<String> Screen=new ArrayList<String>();
		Screen.addAll(handle);
		
		//driver.quit();

	}

}
