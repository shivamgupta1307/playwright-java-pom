package ShivamGupta;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EroomOWNERREGISTERHERE {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","//chromedriver.exe");
	    ChromeDriver driver=new ChromeDriver();
	    driver.get("https://www.eroomrent.in/ownerreg.php");
	    
        WebElement name=driver.findElement(By.name("txtfname"));
	        name.sendKeys("shivsm Gupta");
	        
		WebElement nam=driver.findElement(By.name("txtmobile1"));
           nam.sendKeys("7566818809");
           
        WebElement pass=driver.findElement(By.name("txtPassword"));
           pass.sendKeys("lala@789");
           
        WebElement confpass=driver.findElement(By.name("txtConfirmPassword"));
           confpass.sendKeys("lala@789");
           
        WebElement email=driver.findElement(By.name("txtEmail"));
          email.sendKeys("Shivamgupta1307@gmail.com");
          
         driver.findElement(By.name("btnsubmit")).click();
         
	}
	}


