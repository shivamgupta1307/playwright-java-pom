package Selenium10;

import java.util.ArrayList;
import java.util.List;

import java.util.Iterator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalRunHyperLink {

	public static void main(String[] args) {
		int a=0,b=0;
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		List<WebElement> s=driver.findElements(By.tagName("a"));
		Iterator it= s.iterator();
		
        ArrayList arrlist=new ArrayList();
        
        for(int i=0;i<s.size();i++)
        {
        	WebElement e=(WebElement)s.get(i);
        	String u=e.getAttribute("href");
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
        	
        
        System.out.println("Total HyperLink ="+s.size());
        System.out.println("Total non working Link="+a);
        System.out.println("Total working Link="+b);
	driver.quit();
	}

	

}
