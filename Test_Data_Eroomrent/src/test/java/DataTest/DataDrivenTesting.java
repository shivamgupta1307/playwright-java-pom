package DataTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class DataDrivenTesting {

	public static void main(String[] args) throws IOException {
		
		XSSFWorkbook ExcelWBook;
		XSSFSheet ExcelWSheet;
		                          //path
		File excelfile=new File("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\EroomRentData.xlsx");
		//read File
		FileInputStream inputstream=null;
		
		try {
			inputstream=new FileInputStream(excelfile);
		}
		catch(FileNotFoundException e)
		{
			e.printStackTrace();
			
		}
		
		 ExcelWBook=new XSSFWorkbook(inputstream);
		 
		 ExcelWSheet=ExcelWBook.getSheetAt(0);
		 
		 int TotalRow= ExcelWSheet.getLastRowNum()+1;
		 
		 int TotalCell=ExcelWSheet.getRow(0).getLastCellNum();
		 
		 for(int r=0;r<TotalRow;r++)
		 {
			 for(int c=0;c<TotalCell;c++)
			 {
				 System.out.print(ExcelWSheet.getRow(r).getCell(c).toString());
				 System.out.print("\t");
			 }
			 System.out.println();
		 }
		 
		
		
	
		

	}

}
