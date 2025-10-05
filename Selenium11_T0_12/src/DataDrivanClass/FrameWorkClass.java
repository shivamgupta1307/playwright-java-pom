package DataDrivanClass;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class FrameWorkClass {

	public static void main(String[] args) throws IOException {
		XSSFWorkbook XSSFWBook;
		XSSFSheet  XSSFWSheet;
		
		File FileExcel=new File("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\EroomRentData.xlsx");
		
		FileInputStream inputstream=null;
		
		try 
		{
			
			inputstream=new FileInputStream(FileExcel);
			
		}
		catch(FileNotFoundException e)
		{
			e.printStackTrace();
		}
		
		XSSFWBook=new XSSFWorkbook(inputstream);
		
		XSSFWSheet = XSSFWBook.getSheetAt(0);
		
		int Row= XSSFWSheet.getLastRowNum()+1;
		
		
		int Cell=XSSFWSheet.getRow(0).getLastCellNum();
		
		for(int r=0;r<Row;r++)
		{
			for(int c=0;c<Cell;c++)
			{
			   System.out.print(XSSFWSheet.getRow(r).getCell(c).toString());
			   System.out.print("\t");
			}
			System.out.println();
		}
	}

}
