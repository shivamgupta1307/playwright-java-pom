package SoftwareTest_Class;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_of_fram {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.rediff.com/");
		
		int Totaliframe=driver.findElements(By.tagName("iframe")).size();
		System.out.println("TotalIframe= " +Totaliframe);
		
		driver.switchTo().frame("moneyiframe");
		
		String dt=driver.findElement(By.id("bseindex")).getText();
		System.out.println(dt);
		
		String st=driver.findElement(By.id("nseindex")).getText();
		System.out.println(st);
		
		

	}

}
