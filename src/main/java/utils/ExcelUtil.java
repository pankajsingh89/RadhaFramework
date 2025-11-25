package utils;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

	public static Object[][] getExcelData(String filePath, String sheeName) {

		Object[][] data = null;

		try {
			FileInputStream fis = new FileInputStream(filePath);
			Workbook workbook = new XSSFWorkbook(fis);
			Sheet sheet = workbook.getSheet(sheeName);
			
			int rowCount=sheet.getPhysicalNumberOfRows();
			int colCount=sheet.getRow(0).getLastCellNum();
			
			data=new Object[rowCount-1][colCount];
			
			for(int i=1;i<rowCount;i++) {
				
				Row row=sheet.getRow(i);
				
				for(int j=0;j<colCount;j++) {
					
					Cell cell=row.getCell(j);
					
					if(cell==null) {
						
						data[i - 1][j] = "";
					}
					else {
                        cell.setCellType(CellType.STRING);
                        data[i - 1][j] = cell.getStringCellValue();
				}
			}
			}
				 workbook.close();
		            fis.close();

			} catch (Exception e) {

			e.printStackTrace();
		}

		return data;
	
	}
}
