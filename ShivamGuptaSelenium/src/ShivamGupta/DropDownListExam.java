package ShivamGupta;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.WebElement;

public class DropDownListExam {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C://chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.opencart.com/index.php?route=account/register");
		
		WebElement  element= (WebElement) driver.findElement(By.id("input-country"));
		
		Select dropdown = new Select((org.openqa.selenium.WebElement) element);
		
		  // dropdown.selectByVisibleText("American Samoa");
           //dropdown.selectByValue("99");
		   dropdown.selectByIndex(2);
		if(dropdown.isMultiple())
		{
			System.out.println("Drop down is multiple");
		}
		else
		{
			System.out.println("Drop down is not multiple");
		}
		
		
		List<org.openqa.selenium.WebElement> alldropdownoptions = dropdown.getOptions();
		
		
		System.out.println("Total options:" + alldropdownoptions.size());
		
		for(org.openqa.selenium.WebElement e1:alldropdownoptions)
		{
		System.out.println(e1.getText());
	}
		driver.close();
	}
	
}
	

	
	


