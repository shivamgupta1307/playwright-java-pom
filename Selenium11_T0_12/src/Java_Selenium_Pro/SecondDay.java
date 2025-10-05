package Java_Selenium_Pro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SecondDay {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shivaconceptsolution.com/backupmain/test.html");
		
		driver.findElement(By.id("txt1")).sendKeys("shivam gupta");
		
		driver.findElement(By.name("txt2")).sendKeys("Shiv@789");
		
	WebElement sr= driver.findElement(By.cssSelector("input[type='date']"));
	sr. sendKeys("04-04-2024");
	driver.findElement(By.id("txt4")).sendKeys("7566818809");
	driver.findElement(By.cssSelector("input[value='click']")).sendKeys("best core java");
	driver.findElement(By.cssSelector("input[value='FeMale']")).click();
	driver.findElement(By.name("chk1")).click();
	driver.findElement(By.name("chk2")).click();
	
	
	WebElement ele=  driver.findElement(By.id("c"));
	Select se=new Select(ele);
	se.selectByValue("TestNG");
	
	
	WebElement ele1=driver.findElement(By.name("c[]"));
	Select ac=new Select(ele1);
	ac.selectByIndex(3);

	}

}
