package Nishi;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebtablePro {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
        
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
	   String Table=  driver.findElement(By.xpath("//*[@name=\"BookTable\"]/tbody/tr[1]/th[2]")).getText();
	    
	   System.out.println(Table);
	   
	   List<WebElement> RowList=driver.findElements(By.xpath("//table[@name=\"BookTable\"]/tbody/tr"));
	   System.out.println("Total Row="+RowList.size());
	   List<WebElement>Column=driver.findElements(By.xpath("//*[@name=\"BookTable\"]/tbody/tr/td"));
	   System.out.println("Total Column="+Column.size());
	     
	     for(int r=2;r<=RowList.size();r++)
	     {
	    	 for(int c=1;c<=Column.size();c++)
	    	 {
	    		// String Table1=driver.findElement(By.xpath("//table[@name=\"BookTable\"]/tbody/tr[" + r + "]/td[" + c + "]")).getText();
	    		 String dataTa=driver.findElement(By.xpath("//table[@name='BookTable']/tbody/tr[" + r + "]/th[" + c + "]")).getText();
	    		 
	    		 System.out.println(dataTa); 
	    	 }
	     }
	}

}
