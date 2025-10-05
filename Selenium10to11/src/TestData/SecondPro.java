package TestData;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SecondPro {

	public static void main(String[] args) {
System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
	//Launch Eroomrent webpage
		/*
		driver.get("https://www.eroomrent.in/ownerreg.php");
		
		driver.findElement(By.id("txtfname")).sendKeys("Shivam Gupta");
		
		driver.findElement(By.name("txtPassword")).sendKeys("Shivam@987");
		
		driver.findElement(By.name("txtmobile1")).sendKeys("7566818809");
		
		driver.findElement(By.name("txtConfirmPassword")).sendKeys("Shivam@987");
		
		driver.findElement(By.name("txtEmail")).sendKeys("Shivamgupta1307@gmaoil.com");
	
		driver.findElement(By.name("btnsubmit")).click();
	
      driver.get("https://www.eroomrent.in/ownerlogin.php");
      
         driver.findElement(By.name("txtEmail")).sendKeys("Shivamgupta1307@gmaoil.com");
       
         driver.findElement(By.name("txtPassword")).sendKeys("Shivam@987");
         
       WebElement ele=  driver.findElement(By.name("btnsubmit"));
       
       ele.click();
       
    /*   
       WebElement LogoutButtion=driver.findElement(By.partialLinkText("Logout"));
       String  buttion=LogoutButtion.getText();
       	
       	if(buttion.contains("Logout"))
       	{
       		System.out.println("Login is SuccessFul");
       	}
       	else
       	{
       		System.out.println("Login Failed");
       	}

   
     String ss="Welcome in  Dashboard";
       
       if(ss.equals("Welcome in  Dashboard"))
       {
    	   System.out.println("pass");
    	   
       }
       else
       {
    	   System.out.println("Fail");
    	   
       }
      
    */
       
	}

}
