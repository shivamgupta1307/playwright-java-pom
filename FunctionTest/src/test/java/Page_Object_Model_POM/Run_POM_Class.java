package Page_Object_Model_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Run_POM_Class {
	
	
	public static void main(String args[])
	{
	
		WebDriver driver=new ChromeDriver();
		
		Without_page_factory_Class 	openSide=new Without_page_factory_Class(driver);
		
		driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
		
		openSide.clickMyAct();
		openSide.clickLogin();
		openSide.emailBox("shivamgupta1307@gmail.com");
		openSide.passWdBox("shivam@987");
		openSide.clickNextpg();
		openSide.logoutPage ();
	}

}
