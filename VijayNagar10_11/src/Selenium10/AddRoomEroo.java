package Selenium10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class AddRoomEroo {

	public static void main(String[] args) throws InterruptedException {
System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/ownerlogin.php");
		
		driver.findElement(By.name("txtEmail")).sendKeys("nitinjatav@gmail.com");
		Thread.sleep(2000);
		
		driver.findElement(By.name("txtPassword")).sendKeys("12345678");
		Thread.sleep(2000);
		
		driver.findElement(By.name("btnsubmit")).click();
		driver.findElement(By.partialLinkText("Add Room")).click();
		Thread.sleep(2000);
		
		WebElement Elemet=driver.findElement(By.id("ddllocation"));
		Select dropdown=new Select(Elemet);
		dropdown.selectByVisibleText("Saket Square");
		
		
		WebElement Element1=driver.findElement(By.id("ddlcat"));
	
		Select dropdown1=new Select(Element1);
		
		dropdown1.selectByValue("2");
		Thread.sleep(2000);
		
		WebElement Element2=driver.findElement(By.cssSelector("select[id$='subcat']"));
		//  Element2.click();
		Select dropdown2=new Select(Element2);
		
		dropdown2.selectByValue("7");
		
		WebElement Ele=driver.findElement(By.name("file"));
		Ele.sendKeys("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\testing image\\shivalogo.jpg");
		             
		
		
		
		
		

	}

}
