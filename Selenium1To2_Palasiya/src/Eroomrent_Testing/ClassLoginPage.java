package Eroomrent_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassLoginPage {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/ownerlogin.php");
		driver.findElement(By.name("txtEmail")).sendKeys("chaudadeeksha@gmail.com");
		driver.findElement(By.name("txtPassword")).sendKeys("dc14116209");
		driver.findElement(By.name("btnsubmit")).click();
		
	WebElement ele=driver.findElement(By.partialLinkText("Logout"));
		
		String button="Logout";
		if(button.equals(ele))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("Fail");
		}

	
	}

}
