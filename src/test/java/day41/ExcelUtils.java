package day41;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

	
	public static FileInputStream fis1;
	public static FileOutputStream fos1;
	public static XSSFWorkbook wb;
	public static  XSSFSheet ws;
	public static XSSFRow row;
	public static  XSSFCell cell;
	
	public static int getRowCount(String xFile, String xlsheet)
	{
		try {
			fis1= new FileInputStream(xFile);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			wb= new XSSFWorkbook(fis1);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ws= wb.getSheet(xlsheet);
		int rowCount= ws.getLastRowNum();
		try {
			wb.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			fis1.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return rowCount;
	}
	
	public static int getCellCount(String xFile, String xlsheet, int rownum)
	{
		try {
			fis1 = new FileInputStream(xFile);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			wb=new XSSFWorkbook(fis1);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ws= wb.getSheet(xlsheet);
		row=ws.getRow(rownum);
		int cellCount =row.getLastCellNum();
		try {
			fis1.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			wb.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return rownum;
		
	}
	
	public static int getCellData(String xFile, String xlSheet,int rownum, int column)
	{
		
		return column;
		
	}
	public static void setCellData(String xlfile,String xlsheet,int rownum,int colnum,String data) throws IOException
	{
		fis1=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(fis1);
		ws=wb.getSheet(xlsheet);
		row=ws.getRow(rownum);
		
		cell=row.createCell(colnum);
		cell.setCellValue(data);
		fos1=new FileOutputStream(xlfile);
		wb.write(fos1);		
		wb.close();
		fis1.close();
		fos1.close();
				
	}
	
}
