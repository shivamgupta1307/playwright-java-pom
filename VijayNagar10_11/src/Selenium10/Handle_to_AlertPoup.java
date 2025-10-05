package Selenium10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handle_to_AlertPoup {

	public static void main(String[] args) throws InterruptedException {
				
System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
        
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.shivaconceptsolution.com/backupmain/test3.html");
		driver.findElement(By.cssSelector("input[value='alert']")).click();
		Thread.sleep(2000);
		System.out.println(driver.switchTo().alert().getText());
		driver.switchTo().alert().accept();
		driver.close();
	}

}
