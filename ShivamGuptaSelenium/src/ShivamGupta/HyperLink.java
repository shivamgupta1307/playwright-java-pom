package ShivamGupta;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
public class HyperLink {

	public static void main(String[] args) {
	  System.setProperty("webdriver.crome.driver","cromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
      driver.get("https://www.rgpv.ac.in/");
      List<WebElement> linkElement = driver.findElements(By.tagName("a"));
      System.out.println("Total link on webpage:"+linkElement.size());
      
      
	for
		(WebElement s2:linkElement)
     {
      System.out.println(s2.getText());
      
     }
      
      driver.close();
	}
	
}