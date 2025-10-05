package Page_Object_Model_POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WithOutPOM_Class {

	public static void main(String[] args) {
		
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");

		driver.findElement(By.linkText("My Account")).click();
		
		driver.findElement(By.partialLinkText("Login")).click();
		
		driver.findElement(By.id("input-email")).sendKeys("shivamgupta1307@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("shivam@987");
		
		driver.findElement(By.cssSelector("input[value=\"Login\"]")).click();
		
		driver.findElement(By.linkText("Logout")).click();
		
		
	}

}
