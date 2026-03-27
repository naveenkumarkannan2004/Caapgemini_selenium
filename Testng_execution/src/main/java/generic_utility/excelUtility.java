package generic_utility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
public class excelUtility {
	String FILE_PATH = "./src/main/resources/Excel/VacanciesData.xlsx";
	Workbook wb;
	Sheet sheet;
	
	public void loadExcelFile(String FILE_PATH,String sheetName) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream(FILE_PATH);
		wb=WorkbookFactory.create(fis);
		sheet=wb.getSheet(sheetName);
	}	
	
	public String getDataFromSingleCell(int rowNo,int cellNo) throws Exception {
		String data=sheet.getRow(rowNo).getCell(cellNo).getStringCellValue();
		if(data=="") {
			System.out.println("No data pressent in the cell");
		}
		wb.close();
		return data;
	}
	
	
	
	//write data
	public void writeDataInTheCell(int rowNo,int cellNo,String data) throws IOException {
		Row row=sheet.getRow(rowNo);
		if(row==null) {
			row=sheet.createRow(rowNo);
		}
		Cell cell=row.getCell(cellNo);
		if(cell==null) {
			cell=row.createCell(cellNo);		
		}
		cell.setCellValue(data);
		FileOutputStream fos=new FileOutputStream(FILE_PATH);
		wb.write(fos);
		fos.close();
	}

	// read data
	public Object[][] getDataFromExcelSheet() throws Exception{
		int rowNo = sheet.getLastRowNum();
		int columnNo = sheet.getRow(0).getLastCellNum();
		
		Object[][] data = new Object[rowNo][columnNo];
		for(int i = 1;i<=rowNo;i++) {
			for(int j = 0;j<columnNo;j++) {
				data[i-1][j]=getDataFromSingleCell(i,j);
				
			}
		}
		return data;
	}

}
