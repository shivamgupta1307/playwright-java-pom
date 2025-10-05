package PrecticDemo;



import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Run_Total_Link {

	public static void main(String[] args) {
		
		int a=0,b=0;
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		  WebDriver driver=new ChromeDriver();
		  
		  driver.manage().window().maximize();
		  driver.get("https://www.facebook.com/");
		  List<WebElement> s=driver.findElements(By.tagName("a"));
		  
		  Iterator it=s.iterator();
		  
		  ArrayList arr=new ArrayList();
		  
		  for(int i=0;i<s.size();i++)
		  {
			  WebElement e=(WebElement)s.get(i);
			  String st=e.getAttribute("href");
			  if(e.equals("")||e.equals("#"))
			  {
				  a++;
			  }
			  else
			  {
				  b++;
			  }
			  arr.add(st);
			  System.out.println(st);
			  
		  }
		  for(Object o:arr)
		  {
			  driver.navigate().to(o.toString());
			  driver.navigate().back();
			  driver.navigate().refresh();
		  }
		  
		  System.out.println("TotalLink= "+s.size());
		  System.out.println("Totalworking Link= "+b);
		  System.out.println("Total Not Working Link= "+a);
		  
		  
		
		
		

	}

}
