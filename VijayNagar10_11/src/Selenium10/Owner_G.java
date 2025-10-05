package Selenium10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Owner_G {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
    WebDriver driver=new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://www.eroomrent.in/ownerreg.php");
    
    driver.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys("Shivam gupta");
    
	}

}
