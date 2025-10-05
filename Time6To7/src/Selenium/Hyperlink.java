package Selenium;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hyperlink {

	public static void main(String[] args)
	{
System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.shivaconceptsolution.com/");
		
		int a=0,b=0;
		
		List<WebElement> ele=driver.findElements(By.tagName("a"));
		
		Iterator ir=ele.iterator();
		
		ArrayList arrlist=new ArrayList();
		
		while(ir.hasNext())
		{
			WebElement A=(WebElement)ir.next();
			String s=A.getAttribute("href");
			
			if(s.equals(" ")||s.equals("#"))
			{
				a++;
			}
			else
			{
				b++;
			}
			arrlist.add(s);
			System.out.println(s);
		}
			for(Object O:arrlist)
			{
				driver.navigate().to(O.toString());
				driver.navigate().back();
				driver.navigate().refresh();
			}
			System.out.println("Total Hyperlinks are "+ele.size());
			System.out.println("Total non Working Hyperlinks are "+a);
			System.out.println("Total working Hyperlinks are "+b);
		}
		
	

	}


