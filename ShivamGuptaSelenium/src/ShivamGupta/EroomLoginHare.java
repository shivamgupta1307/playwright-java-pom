package ShivamGupta;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EroomLoginHare {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","c://chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.eroomrent.in/ownerlogin.php");
		WebElement  email=driver.findElement(By.name("txtEmail"));
		 email.sendKeys("SomuG123@gmail.com");
	    WebElement pass=driver.findElement(By.name("txtPassword"));
	     pass.sendKeys("Shiv@1234");
	    driver.findElement(By.name("btnsubmit")).click();
	    

	}

}

//Owner Login Form ID
//SomJi@gmail.com
//Somu@1307