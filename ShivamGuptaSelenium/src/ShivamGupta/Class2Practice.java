package ShivamGupta;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Class2Practice {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\shivam gupta\\Downloads\\chromedriver_win32\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.oracle.com/in/java/technologies/downloads/#jdk17-windows");
		driver.get("http://eroomrent.in");
		
		driver.findElement(By.partialLinkText("Contact")).click();
		
		String contacturl = driver.getCurrentUrl();
		
		System.out.println("Contact page url is "+contacturl);
		
		driver.findElement(By.partialLinkText("FAQ")).click();
		
		String faqurl = driver.getCurrentUrl();
		
		System.out.println("FAQ page url is "+faqurl);
		
		driver.close();

	}

}
/*driver.get("https://www.oracle.com/in/java/technologies/downloads/#jdk17-windows");

String s =driver.getCurrentUrl();

System.out.println(s);*/
