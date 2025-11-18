package day40;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


//Excel File--->Workbook--->Sheets--->Rows----Cells


public class ReadingExcel {

	public static void main(String[] args) throws IOException {
		FileInputStream fis1 =new FileInputStream(System.getProperty("user.dir")+"\\testdata\\Data.xlsx");
		
		XSSFWorkbook wb =new XSSFWorkbook(fis1);
		XSSFSheet sheet =wb.getSheet("Sheet1");
		XSSFRow row =sheet.getRow(0);
		System.out.println("No of rows "+sheet.getLastRowNum());
		System.out.println("No of cells "+row.getLastCellNum());
		
		for(int i=0;i<=sheet.getLastRowNum();i++)
		{
			row=sheet.getRow(i);
			for(int j=0;j<row.getLastCellNum();j++)
			{
//We can direclty print row.getCell(j)
			//	System.out.print(row.getCell(j).toString()+"\t"+"\t");
				
//or else We can create Variable XSSFCell variable
				
				XSSFCell cell =row.getCell(j);
				System.out.print(cell.toString()+"\t"+"\t");
			}
			System.out.println();
		}
		wb.close();
		fis1.close();
		
	}

}








