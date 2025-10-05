package DemoData;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassFirst {

	public static void main(String[] args) {
		
System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
	
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();

  driver.get("https://testing.eroomrent.in/");
		
  String s1=driver.getCurrentUrl();
  System.out.println("URL= "+ s1);
  
  System.out.println("Title= "+driver.getTitle());
  
  String s2=driver.getPageSource();
  System.out.println("SourcePage= "+s2);
  
  driver.findElement(By.partialLinkText("FAQ")).click();
  driver.findElement(By.partialLinkText("Contact Us")).click();
  
  driver.quit();
 

	}

}
