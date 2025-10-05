package Selenium10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EroomRegFo {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/ownerreg.php");
		
		driver.findElement(By.id("txtfname")).sendKeys("ShivamGupta");
		
		driver.findElement(By.id("txtmobile1")).sendKeys("7566818809");
		
		driver.findElement(By.id("txtpass")).sendKeys("Div@147");
		
		driver.findElement(By.id("txtcpass")).sendKeys("Div@147");
		
		driver.findElement(By.name("txtEmail")).sendKeys("shivamgupta1307@gmail.com");
		
	driver.findElement(By.xpath("//html/body/div[1]/div/form/div[6]/input")).click();
		
	}

}
