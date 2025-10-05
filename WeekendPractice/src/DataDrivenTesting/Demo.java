package DataDrivenTesting;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

import org.apache.poi.xssf.usermodel.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {

	  
	
	private static final String ExcelWSeet = null;

	public static void main(String[] args) throws IOException {
		
		XSSFWorkbook ExcelWBook;
		XSSFSheet ExcelWSheet;
		
		File fileExcel=new File("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\EroomRentData.xlsx");
		
		FileInputStream inputStream=null;
		try {
			inputStream=new FileInputStream(fileExcel);		}
		catch(FileNotFoundException e)
		{
			e.printStackTrace();
		}
		
	ExcelWBook=new	XSSFWorkbook(inputStream);
		
		ExcelWSheet=ExcelWBook.getSheetAt(0);
		
		int totalRow=ExcelWSheet.getLastRowNum()+1;
		
		int totalCell=ExcelWSheet.getRow(0).getLastCellNum()+1;
		
		for(int currentRow=1;currentRow<totalRow;currentRow++)
		{
			System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.eroomrent.in/ownerlogin.php");
			
			driver.findElement(By.name("txtEmail")).sendKeys(ExcelWSheet.getRow(currentRow).getCell(0).toString());
			driver.findElement(By.name("txtPassword")).sendKeys(ExcelWSheet.getRow(currentRow).getCell(1).toString());
		  
			driver.findElement(By.name("btnsubmit")).click();
		     driver.close();
		}
		
		
		
		
		
	

	}

	

	

}
