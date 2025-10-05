package Selenium10;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrectisClass {

	public static void main(String[] args) {
		int a=0,b=0;
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in");
		
	   WebElement ele= driver.findElement(By.tagName("nav"));
		int i=ele.findElements(By.tagName("a")).size();
		System.out.println("Total headerlink="+i);
		
		WebElement ele1=driver.findElement(By.tagName("footer"));
		int s=ele1.findElements(By.tagName("a")).size();
         System.out.println("Total Footerlink="+s);	
         
         List<WebElement> ad=driver.findElements(By.tagName("a"));
         Iterator ir=ad.iterator();
         ArrayList arrlist=new ArrayList();
         
         for(int j=0;j<ad.size();j++)
         {
        	WebElement Web=(WebElement)ad.get(j);
        	String u=Web.getAttribute("href");
        	if(u.equals("")||u.equals("#"))
        	{
        		a++;
        	}
        	else
        	{
        		b++;
        	}
        	arrlist.add(u);
        	System.out.println(u);
         }
         for(Object o:arrlist)
         {
        	 driver.navigate().to(o.toString());
        	 driver.navigate().back();
        	 driver.navigate().refresh();
        	 
         }
         System.out.println("Total Link="+ad.size());
         System.out.println("Non WorkingLink="+a);
         System.out.println("Working Link="+b);
		

	}

}
