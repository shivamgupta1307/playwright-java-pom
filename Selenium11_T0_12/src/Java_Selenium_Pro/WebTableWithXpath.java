package Java_Selenium_Pro;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableWithXpath {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement ele=driver.findElement
		(By.xpath("//div[@class=\"widget-content\"]/table/tbody/tr[2]/td[1]"));
		
		System.out.println(ele.getText());
		
		List<WebElement> Row=driver.findElements(By.xpath
			("//div[@class=\"widget-content\"]/table/tbody/tr"));
		System.out.println("Total Rows="+Row.size());
		
		List<WebElement> Cell=driver.findElements(By.xpath
				("//div[@class=\"widget-content\"]/table/tbody/tr/th"));
		System.out.println("Total Cell="+Cell.size());

		
		  for(int r=2;r<=Row.size();r++)
	        {
	          for(int c=1;c<=Cell.size();c++)
	        	{
	        
	           String tableData=driver.findElement(By.xpath("//table[@name='BookTable']/tbody/tr[" + r + "]/td[" + c + "]")).getText();
	        	                                                 		
	        		System.out.println(tableData);
	        		
	        	}
	        }

	
	
	}

}
