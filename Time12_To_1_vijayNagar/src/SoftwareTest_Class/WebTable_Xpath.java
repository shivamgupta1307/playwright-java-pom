package SoftwareTest_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable_Xpath {

	public static void main(String[] args) {
System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		String cellTestPrint=driver.findElement
(By.xpath("//div[@class='widget-content']/table/tbody/tr[3]/td[1]")).getText();
	    System.out.println(cellTestPrint);	
	    
	    String dataJs_Print=driver.findElement
	   (By.xpath("//table[@name='BookTable']/tbody/tr[4]/td[3]")).getText();
	    System.out.println(dataJs_Print);
	
	}

}
