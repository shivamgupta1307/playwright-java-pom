package Selenium10;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EroomRentLink {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/");
		
		List<WebElement> TotalLink=driver.findElements(By.tagName("a"));
		System.out.println("TotalLink="+TotalLink.size());
		
		
		
		
		WebElement Header=driver.findElement(By.tagName("nav"));
		int A=Header.findElements(By.tagName("a")).size();
		System.out.println("Total HeaderLink="+A);
		
		WebElement footer=driver.findElement(By.tagName("footer"));
		int B=footer.findElements(By.tagName("a")).size();
		System.out.println("Total FooterLink="+B);
	

	}

}
