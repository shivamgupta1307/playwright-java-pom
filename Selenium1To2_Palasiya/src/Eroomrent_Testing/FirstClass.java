package Eroomrent_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstClass {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.shivaconceptsolution.com/backupmain/test.html");
		
		driver.findElement(By.id("txt1")).sendKeys("Shivam gupta");
		
		driver.findElement(By.name("txt2")).sendKeys("Data@456");
		
		driver.findElement(By.id("txt3")).sendKeys("Shivamgupta1307@gmail.com");
		
		driver.findElement(By.cssSelector("input[width=\"100\"]")).sendKeys("15-04-2024");
		
		driver.findElement(By.cssSelector("input[width=\"400\"]")).sendKeys("java");
        driver.findElement(By.xpath("/html/body/input[18]")).sendKeys("Python");
		driver.close();
	}

}
