package Java_Selenium_Pro;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaProject {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.eroomrent.in/");
		//TotalLink for Appliction
		List<WebElement> ese=driver.findElements(By.tagName("a"));
		
		System.out.println("Total Link= "+ese.size());
		
		//Total HeaderLink
		WebElement ele=driver.findElement(By.tagName("nav"));
		int sc=ele.findElements(By.tagName("a")).size();
		System.out.println("Total HeaherLink="+sc);
		
		//Total Footer Link
		WebElement ese1=driver.findElement(By.tagName("footer"));
		int dc=ese1.findElements(By.tagName("a")).size();
		System.out.println("Total Footer Link="+dc);
		

	}

}
