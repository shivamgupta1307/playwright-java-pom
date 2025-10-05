package TestSelenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		List <WebElement>Row=driver.findElements(By.xpath("//table[@name=\"BookTable\"]/tbody/tr"));
		System.out.println(Row.size());
		
		List <WebElement>Cell=driver.findElements(By.xpath("//table[@name=\"BookTable\"]/tbody/tr/th"));
		System.out.println(Cell.size());
		
		for(int r=2;r<=Row.size();r++)
		{
			for(int c=1;c<=Cell.size();c++)
			{
				WebElement Table=driver.findElement(By.xpath("//table[@name=\"BookTable\"]/tbody/tr["+r+"]/td["+c+"]"));
				System.out.println(Table.getText());
			}
		}
		
		
	}

}
