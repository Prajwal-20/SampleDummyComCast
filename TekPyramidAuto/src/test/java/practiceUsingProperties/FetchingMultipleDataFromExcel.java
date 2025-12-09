package practiceUsingProperties;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchingMultipleDataFromExcel {

	public void getDataFromExcel(String sheet) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\USER\\OneDrive\\Desktop\\TestData\\ProdList.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheet);
		int rowCount = sh.getLastRowNum();
		int cellCount = sh.getRow(rowCount).getLastCellNum();
		
				//getPhysicalNumberOfCells();
				//
		
		for(int i=1;i<=rowCount;i++) {
			 Row r = sh.getRow(i);
			 for(int j=0;j<cellCount;j++) {
				 String  data = r.getCell(j).getStringCellValue();
				  System.out.print(data+"\t"+"\t");
			 }
			 System.out.println();
		}
		
		wb.close();
		
		
	}
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FetchingMultipleDataFromExcel fm= new FetchingMultipleDataFromExcel();
		fm.getDataFromExcel("Mobile");
	}
}
