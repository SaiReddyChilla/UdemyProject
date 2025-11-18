package day41;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FDcalculatorPra {

	public static void main(String[] args) throws IOException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india-sbi/fixed-deposit-calculator-SBI-BSB001.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		String filepath = System.getProperty("user.dir")+"\\testdata\\caldata.xlsx";
		
		int rows = ExcelUtils1.getRowCount(filepath, "Sheet1");
		
		for(int i=1;i<=rows;i++)
		{
		//	1)reading data from excel

			String pric = ExcelUtils1.getCellData(filepath,"Sheet1", i, 0);
			String ratedOfInterst = ExcelUtils1.getCellData(filepath, "Sheet1", i, 1);
			String per1=ExcelUtils1.getCellData(filepath, "Sheet1", i, 2);
			String per2=ExcelUtils1.getCellData(filepath, "Sheet1", i, 3);
			String fre=ExcelUtils1.getCellData(filepath, "Sheet1", i, 4);
			String exp_mvalue= ExcelUtils1.getCellData(filepath, "Sheet1", i, 5);
			
		//2)pass above data into application
			//driver.findElement(By.xpath("//input[@id='principal']"))
			
		}
		
		
		
	}

}
