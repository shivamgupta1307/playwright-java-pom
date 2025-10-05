package ShivamGupta;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class EroomTask1 {
     
	public static void main(String[] args) throws InterruptedException {
		System.getProperty("webdriver.chrome.driver","chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.eroomrent.in/index.php");
		Thread.sleep(2000);
		driver.findElement(By.partialLinkText("Contact us")).click();
		driver.navigate().back(); 
		Thread.sleep(3000);
		driver.findElement(By.partialLinkText("FAQ")).click();
		driver.navigate().forward();
		driver.navigate().back();

	}
}
