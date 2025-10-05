package Framework;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class First_FramWork {
    public WebDriver driver; 
	public static void main(String[] args) throws IOException 
		{
			XSSFWorkbook ExcelWBook;
			XSSFSheet ExcelWSheet;

			File excelFile = new File("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\EroomRentData.xlsx");

			FileInputStream inputStream = null;

			try {
				inputStream = new FileInputStream(excelFile);

			} catch (FileNotFoundException e) {
				e.printStackTrace();

			}

			ExcelWBook = new XSSFWorkbook(inputStream);

			ExcelWSheet = ExcelWBook.getSheetAt(0);

			int TotalRow = ExcelWSheet.getLastRowNum() + 1;

			int TotalCell = ExcelWSheet.getRow(0).getLastCellNum();

			for (int currentRow = 0; currentRow < TotalRow; currentRow++)
			{
				for (int currentCell = 0; currentCell < TotalCell; currentCell++) {
					System.out.print(ExcelWSheet.getRow(currentRow).getCell(currentCell).toString());
					System.out.print("\t");
				}
				System.out.println();
			}
			
			
		}
	}


