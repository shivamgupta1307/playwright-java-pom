package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTabale {

	public static void main(String[] args) {
System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/shivam%20gupta/OneDrive/Desktop/Prectic.html");

	String table=driver.findElement(By.xpath("/html/body/table/tbody/tr[2]/td[2]")).getText();
	System.out.println(table);
	
	List<WebElement> RowList=driver.findElements(By.xpath("/html/body/table/tbody/tr"));
	System.out.println("Total Row="+RowList.size());
	
	List<WebElement> columnList=driver.findElements(By.xpath("/html/body/table/tbody/tr/th"));
	System.out.println("Total Column="+columnList.size());
	    for(int r=2;r<=RowList.size();r++)
	    {
	    	for(int c=1;c<=columnList.size();c++)
	    	{
	    		String Totalcell=driver.findElement(By.xpath("/html/body/table/tbody/tr[" + r + "]/td[" + c +"]")).getText();
	    		System.out.println(Totalcell);
	    	}
	    }
	
	}

}
