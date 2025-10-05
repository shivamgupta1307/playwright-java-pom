package SoftwareTest_Class;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Class {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("C:/Users/shivam%20gupta/OneDrive/Desktop/Prectic.html");
		
	String print=	driver.findElement(By.xpath
			("/html/body/table/tbody/tr[2]/td[2]")).getText();
   System.out.println(print);
   
   List <WebElement> RowList=driver.findElements
		   (By.xpath("/html/body/table/tbody/tr"));
   System.out.println("TotalRow= "+RowList.size());
   
   List <WebElement> Cell=driver.findElements
		   (By.xpath("/html/body/table/tbody/tr/th"));
   System.out.println("TotalCell= "+Cell.size());
   
   for(int r=2;r<=RowList.size();r++)//r=1,2,3
   {
	   for(int c=1;c<=Cell.size();c++)//c=1,2,3,4
	   {
String TotalCellprint=driver.findElement
(By.xpath("/html/body/table/tbody/tr["+ r +"]/td["+ c +"]")).getText();
		   System.out.println(TotalCellprint);  
	   }
   }
	
	}//tagname[@class="clear"]/tagname/tagname

}
