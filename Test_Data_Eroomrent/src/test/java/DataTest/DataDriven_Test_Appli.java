package DataTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DataDriven_Test_Appli {

	public static void main(String[] args) throws IOException {
	
		XSSFWorkbook ExcelWBook;
		XSSFSheet    ExcelWSheet;
		
		File excelfile=new File("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\TestData_Excel1.xlsx");
                                //"C:\\Users\\shivam gupta\\OneDrive\Desktop\TestData_Excel1.xlsx"
		FileInputStream intputstream=null;
		
		try {
			intputstream=new FileInputStream(excelfile);
		}
		catch(FileNotFoundException e)
		{
			e.printStackTrace();
		}
		
		ExcelWBook=new XSSFWorkbook(intputstream);
		
		ExcelWSheet=ExcelWBook.getSheetAt(0);
		
		int Totalrow=ExcelWSheet.getLastRowNum()+1;
		
		int Totalcell=ExcelWSheet.getRow(0).getLastCellNum();
		
		for(int c=1;c<Totalrow;c++)
		{
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
			
			driver.findElement(By.partialLinkText("My Account")).click();
			driver.findElement(By.partialLinkText("Login")).click();
			WebElement ele=driver.findElement(By.id("input-email"));
			ele.sendKeys(ExcelWSheet.getRow(c).getCell(0).toString());
			
			WebElement ele1=driver.findElement(By.id("input-password"));
			ele1.sendKeys(ExcelWSheet.getRow(c).getCell(1).toString());
			
			driver.findElement(By.cssSelector("input[value='Login']")).click();
		}
		
		 try {
	        	ExcelWBook.close();
	        	
	        }
	        catch(FileNotFoundException e)
	        {
	        	
	        	//
	        	e.printStackTrace();
	        }

		
		
		
	}

}
