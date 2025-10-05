package Nishi;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Example5 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://www.eroomrent.in/ownerreg.php");
	    Thread.sleep(2000);
        WebElement name=driver.findElement(By.name("txtfname"));
	        name.sendKeys("shivsm Gupta");
	        Thread.sleep(2000);   
		WebElement nam=driver.findElement(By.name("txtmobile1"));
           nam.sendKeys("7566818809");
           Thread.sleep(2000);  
        WebElement pass=driver.findElement(By.name("txtPassword"));
           pass.sendKeys("lala@789");
           Thread.sleep(2000);
        WebElement confpass=driver.findElement(By.name("txtConfirmPassword"));
           confpass.sendKeys("lala@789");
           Thread.sleep(2000);
        WebElement email=driver.findElement(By.name("txtEmail"));
          email.sendKeys("Shivamgupta1307@gmail.com");
          Thread.sleep(2000);
       //  driver.findElement(By.name("btnsubmit")).click();
         
	}

}
