package Selenium10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SecondDay {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shivaconceptsolution.com/backupmain/test.html");
		
		//String ele=driver.getPageSource();
		//System.out.println(ele);
        
		WebElement ele=driver.findElement(By.id("txt1"));
		ele.sendKeys("Shivam");
		
		WebElement ele1=driver.findElement(By.id("txt2"));
		ele1.sendKeys("Shiv@12589");
		
		WebElement ele2=driver.findElement(By.id("txt3"));
		ele2.sendKeys("Shivamgupta1307@gmail.com");
		
		driver.findElement(By.cssSelector("input[type=\"date\"]")).sendKeys("17-02-2024");
		
		driver.findElement(By.partialLinkText("Click")).click();
	}

}
