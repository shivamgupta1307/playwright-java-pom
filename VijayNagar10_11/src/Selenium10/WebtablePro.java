package Selenium10;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebtablePro {
   public static WebDriver driver;
	public static void main(String[] args) 
	{
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		 driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/shivam%20gupta/OneDrive/Desktop/Prectic.html");
		 
		String Table=driver.findElement(By.xpath
				("/html/body/table/tbody/tr[2]/td[1]")).getText();
		System.out.println(Table);
		
		List<WebElement> Row=driver.findElements(By.xpath
				("/html/body/table/tbody/tr"));
		System.out.println("Total Row="+Row.size());
		
		List<WebElement> cols=driver.findElements
				(By.xpath("/html/body/table/tbody/tr/td"));
      System.out.println("Total cols="+cols.size());
      
      for(int r=2;r<=Row.size();r++)
      {
    	  for(int c=1;c<=r;c++)
    	  {
    		  String Table1=driver.findElement
    	(By.xpath("/html/body/table/tbody/tr["+r+"]/td["+c+"]")).getText();
    			System.out.println(Table1);  
    	  }
      }
      
      
	}

}
