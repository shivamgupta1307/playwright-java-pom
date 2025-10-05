package Java_Selenium_Pro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPoup_cLASS {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.shivaconceptsolution.com/backupmain/test3.html");
	WebElement ele=	driver.findElement(By.cssSelector("input[value=\"alert\"]"));
	ele.click();
	System.out.println(driver.switchTo().alert().getText());
	driver.switchTo().alert().accept();
	
	WebElement ele1=	driver.findElement(By.cssSelector("input[value=\"confirm\"]"));
	
	ele1.click();
	System.out.println(driver.switchTo().alert().getText());

	driver.switchTo().alert().dismiss();
	
	
	
	}

}
