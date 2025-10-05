package TestSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class class2 {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/ownerreg.php");
		
		driver.findElement(By.id("txtfname")).sendKeys("shivam Gupta");
		driver.findElement(By.name("txtmobile1")).sendKeys("9893527856");
		

	}

}
