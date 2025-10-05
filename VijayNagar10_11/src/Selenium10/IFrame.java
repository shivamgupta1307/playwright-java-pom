package Selenium10;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IFrame {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/");
		
		driver.findElement(By.xpath("//div[@id=\"collapsibleNavbar\"]/ul/li[2]")).click();
		
	/*	driver.switchTo().frame("moneyiframe");
		String ele=	driver.findElement(By.id("nseindex")).getText();
	
	System.out.println(ele);
	
	
	int  ele2=driver.findElements(By.tagName("iframe")).size();
    System.out.println("Total IFrame="+ele2);
    
   // iframe  /html/body/nav/div/div/ul/li[2]
	*/
	}

}
