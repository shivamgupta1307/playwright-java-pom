package ShivamGupta;



import javax.swing.Action;

//import java.util.Collection;

//import org.checkerframework.checker.calledmethods.qual.EnsuresCalledMethodsIf.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Action;
//import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.Select;



public class NewProject {

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","c://chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in");
		
		WebElement ri=driver.findElement(By.partialLinkText("Owner-G"));
		Actions act=new Actions(driver);
		act.moveToElement(ri).perform();
		 
		WebElement s1=driver.findElement(By.partialLinkText("login"));
		s1.click();
	
		 WebElement email=driver.findElement(By.name("txtEmail"));
	     email.sendKeys("SomuG123@gmail.com");
	    
	     WebElement pass=driver.findElement(By.name("txtPassword"));
		 pass.sendKeys("Shiv@12345");
	     Thread.sleep(2000);
	    
	     driver.findElement(By.name("btnsubmit")).click();
	     Thread.sleep(3000);
	    
	     driver.findElement(By.partialLinkText("View Room")).click();
		//String view1 = driver.getCurrentUrl();
		Thread.sleep(3000);
		
		driver.findElement(By.partialLinkText("Add Room")).click();
		//String add1 = driver.getCurrentUrl();
		Thread.sleep(3000);
		
		WebElement element = driver.findElement(By.id("ddllocation"));
		Select dropdown= new Select(element);
		dropdown.selectByVisibleText("Vijay Nagar");
		Thread.sleep(2000);
		
        WebElement element1 = driver.findElement(By.name("ddlcat"));
		Select dropdown1= new Select(element1);
		dropdown1.selectByVisibleText("Hostel");
		Thread.sleep(3000);
		
		 WebElement element2 = driver.findElement(By.id("subcat"));
			Select dropdown2= new Select(element2);
			dropdown2.selectByVisibleText("Girls");
			Thread.sleep(2000);
			
			WebElement place=driver.findElement(By.name("txtdesc"));
			 place.sendKeys("Panna is a city and a municipality in Panna district in the Indian state of Madhya Pradesh. ");
			 Thread.sleep(3000);
			 
			/*WebElement button= driver.findElement(By.name("file"));
			Actions act =new Actions(driver);
			act.moveToElement(button).click().perform();*/
			 
		     driver.findElement(By.xpath("/html/body/div[2]/div/div[2]/center/form/table/tbody/tr[6]/td/input")).sendKeys("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\home.photo.jpg");
			 Thread.sleep(3000);
			 
			WebElement amount=driver.findElement(By.name("txtamount"));
		     amount.sendKeys("5000");

		     WebElement facility=driver.findElement(By.name("txtfacility"));
		     facility.sendKeys("The term “Room facilities” typically describes utilities or areas designated to facilitate an activity");
		     Thread.sleep(3000);
		     
		     driver.findElement(By.name("btnsubmit")).click();
		     Thread.sleep(3000);
		     
		     driver.findElement(By.partialLinkText("View Room")).click();
		     Thread.sleep(3000);
		    
		  
		     //List rowList = (List) driver.findElements(By.xpath("/html/body/div[2]/div/div[2]/center/table/tbody/tr/td[1]"));
		     

		     //List columnList = (List) driver.findElements(By.xpath("/html/body/div[2]/div/div[2]/center/table/tbody/tr/th"));
		     

		     
		     driver.findElement(By.partialLinkText("Logout")).click();
				//String log = driver.getCurrentUrl();
				//Thread.sleep(2000);*/
	}
}

		
				

