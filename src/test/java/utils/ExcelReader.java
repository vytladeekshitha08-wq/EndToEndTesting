package utils;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

	public static String[][] getData(String filePath,  String sheetName)
	{
		String[][] data=null;
	
		try {
			
			FileInputStream fis= new FileInputStream("C:\\Users\\Lenovo\\eclipse-workspace\\ECommerceEndToEndTesting\\src\\test\\resources\\LoginData.xlsx");
			XSSFWorkbook workbook= new XSSFWorkbook(fis);
			XSSFSheet sheet=workbook.getSheet("LoginTestData");
			
			
			int rowCount=sheet.getPhysicalNumberOfRows();//5
			int colCount=sheet.getRow(0).getLastCellNum();
			data=new String[rowCount-1][colCount];
			
			for(int i=1;i<rowCount;i++) {
				for(int j=0;j<colCount;j++) {
					data[i-1][j]=sheet.getRow(i).getCell(j).toString();
				}
				workbook.close();
				
			}	
		}
		
		catch(Exception e){
			
			e.printStackTrace();
		}
		
		return data;
	}
	
	
	
	
	
	
	
	
}
