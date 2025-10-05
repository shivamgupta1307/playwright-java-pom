package Nishi;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FastProgramEroom {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver(); 
        driver.get("https://www.eroomrent.in");
        driver.manage().window().maximize();
        
        Thread.sleep(2000);
        driver.findElement(By.partialLinkText("Home")).click();
        driver.navigate().back();
        
        Thread.sleep(2000);
        driver.findElement(By.partialLinkText("Contact Us")).click();
        driver.navigate().back();
        
        Thread.sleep(2000);
        driver.findElement(By.partialLinkText("FAQ")).click();
        driver.navigate().back();
       
        Thread.sleep(2000); 
        driver.findElement(By.partialLinkText("About Us")).click();
       
        
	}

}
