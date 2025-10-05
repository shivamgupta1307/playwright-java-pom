package TTSselenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HeaderAndFooter {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		//System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe"
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.eroomrent.in/");
		driver.manage().window().maximize();
		
		WebElement Header=driver.findElement(By.tagName("nav"));
		int c=Header.findElements(By.tagName("a")).size();
		System.out.println(c);
		WebElement Footer=driver.findElement(By.tagName("footer"));
		int c1=Footer.findElements(By.tagName("a")).size();
		System.out.println(c1);
		Thread.sleep(1000);
		driver.findElement(By.partialLinkText("FAQ")).click();
		driver.navigate().back();
		Thread.sleep(1000);
		driver.findElement(By.tagName("About Us")).click();

	}

}
