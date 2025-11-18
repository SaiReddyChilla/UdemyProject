package day40;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WrittingDynamicDataInExcel {

	public static void main(String[] args) {

			FileOutputStream fos = null;
			try {
				fos = new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\myfile.xlsx");
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		
		XSSFWorkbook workbook = new XSSFWorkbook();
		
		XSSFSheet sheet = workbook.createSheet("DynamicData");
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a no of rows ");
		
		int noOfRows=sc.nextInt();
		
		System.out.println("Enter no of cells ");
		
		int noOfCells = sc.nextInt();
		XSSFRow row ;
		for(int i=0;i<=noOfRows;i++)
		{
			 row = sheet.createRow(i);
			
			for(int j=0;j<noOfCells;j++)
			{
				XSSFCell cell = row.createCell(j);
				cell.setCellValue(sc.next());
			}
		}
		
		try {
			workbook.write(fos);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			workbook.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			fos.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("File created ");
	}

}
