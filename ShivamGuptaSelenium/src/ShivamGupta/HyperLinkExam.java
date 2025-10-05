package ShivamGupta;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HyperLinkExam {

	public static void main(String[] args) {
	 System.setProperty("webdriver.chrome.driver","//chromedriver.exe");
	  WebDriver driver=new ChromeDriver();
      driver.get("https://www.eroomrent.in/");
      
      //capture title of webpage and print
      String title =driver.getTitle();
      System.out.print("page Title:"+title);
      
      //capture url of the webpage
      System.out.println("URL: "+driver.getCurrentUrl());
      
      //caputure page source
     /* System.out.println("page source" +driver.getPageSource());*/

      
      
	}

}
