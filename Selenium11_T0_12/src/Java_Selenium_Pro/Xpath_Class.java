package Java_Selenium_Pro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Class {

	public static void main(String[] args) {
		
System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.shivaconceptsolution.com/backupmain/test.html");
		
		driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("Shiva@123gmail.com");
		
		driver.findElement(By.xpath("//input[@id=\"b\"]")).sendKeys("Java");
	}

}
