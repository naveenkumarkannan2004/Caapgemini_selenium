package Excel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class readatafromExcel {
	@Test
	public void test() throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\acer\\Downloads\\seleniumExcel2.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sheet=wb.getSheet("Sheet1");	
		int lastrow=sheet.getLastRowNum();
		for(int i=0;i<=lastrow;i++) {
			for(int j=0;j<=lastrow;j++) {
			Row row=sheet.getRow(i);
			Cell cell=row.getCell(j);
			String vacancyName=cell.getStringCellValue();
			System.out.println(vacancyName);
			}
			
		}
		
		
		
	}

}
