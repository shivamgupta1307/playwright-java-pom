package Page_Object_Model_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class page_factory_Class {
	WebDriver driver;
	page_factory_Class(WebDriver d)
	{
		driver=d;
		PageFactory.initElements(driver,this);
		
		
	}
	
	@FindBy(partialLinkText="My Account")
	WebElement myAcount;
	
	@FindBy(partialLinkText = "My Account")
	WebElement MyAccount;
	

}
