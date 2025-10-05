package TestSelenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathWithWebtable {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Users/shivam%20gupta/OneDrive/Desktop/Prectic.html");
		
		WebElement ele=driver.findElement(By.xpath
				("html/body/table/tbody/tr[3]/td[2]"));
		System.out.println(ele.getText());         

		List<WebElement> ele1=driver.findElements
				(By.xpath("html/body/table/tbody/tr"));
		
		System.out.println("TotalRow= "+ele1.size());
	

		List<WebElement> ele2=driver.findElements
				(By.xpath("html/body/table/tbody/tr/th"));
		
		System.out.println("TotalCell= "+ele2.size());
		
		
		for(int r=2;r<=ele1.size();r++)
		{
			for(int c=1;c<=ele2.size();c++)
			{
				WebElement ele4=driver.findElement
						(By.xpath("html/body/table/tbody/tr["+r+"]/td["+c+"]"));
				System.out.println(ele4.getText()); 
			}
		}
	}
	

}
