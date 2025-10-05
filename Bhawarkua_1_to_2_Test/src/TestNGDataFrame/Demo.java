package TestNGDataFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testing.eroomrent.in/ownerlogin.php");
		driver.findElement(By.name("txtEmail")).sendKeys("shivamgupta1307@gmail.com");
		driver.findElement(By.name("txtPassword")).sendKeys("Shiva$789");
		driver.findElement(By.name("btnsubmit")).click();
	String ele=	driver.findElement(By.partialLinkText("Logout")).getText();
		
		String st="Logout";
		if(ele.equals(st))
		{
			System.out.println("pass");
		}
		else 
		{
			System.out.println("Fail");
		}
	}

}
