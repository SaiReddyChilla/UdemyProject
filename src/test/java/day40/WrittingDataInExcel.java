package day40;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WrittingDataInExcel {

	public static void main(String[] args) throws FileNotFoundException {

			FileOutputStream fis1=new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\dataWritting.xlsx");
		
		XSSFWorkbook wb =new XSSFWorkbook();
		
		XSSFSheet sheet =wb.createSheet("Regression");
		
		XSSFRow  row =sheet.createRow(0);
		
		row.createCell(0).setCellValue("java");
		row.createCell(1).setCellValue(17);
		row.createCell(2).setCellValue("Automation");
		
		XSSFRow row2 = sheet.createRow(1);
		
		row2.createCell(0).setCellValue("Python");
		row2.createCell(1).setCellValue(3);
		row2.createCell(2).setCellValue("Automation");
		
		XSSFRow row3= sheet.createRow(2);
		row3.createCell(0).setCellValue("C#");
		row3.createCell(1).setCellValue(5);
		row3.createCell(2).setCellValue("Automation");
		
		try {
			wb.write(fis1);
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
		try {
			fis1.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("file is created");
		
	}

}
