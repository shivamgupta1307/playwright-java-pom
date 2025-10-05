package Java_Selenium_Pro;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathClass {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Users/shivam%20gupta/OneDrive/Desktop/Prectic.html");
		
		String Cell=driver.findElement(By.xpath("/html/body/table/tbody/tr[2]/td[1]"))
				.getText();
	     System.out.println(Cell);
	     
List<WebElement>TotalRow=driver.findElements(By.xpath("/html/body/table/tbody/tr"));
	     System.out.println("TotalRows="+TotalRow.size());

List<WebElement>Totalcell=driver.findElements (By.xpath("/html/body/table/tbody/tr/td"));
	     System.out.println("TotalCell="+Totalcell.size());
	     
	  for(int r=2;r<=3;r++)
	  {
		  for(int c=1;c<=4;c++)
		  {
 String TotalCell=driver.findElement(By.xpath("/html/body/table/tbody/tr["+ r +"]/td["+ c +"]")).getText();
			    
                                       
 System.out.println(TotalCell); 
		  }
	  }
	     
	     
	     
	}

}
