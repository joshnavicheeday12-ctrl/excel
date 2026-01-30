package excelsample;

import java.io.IOException;

public class Excel_ex {
	
	public static void main(String[] args) throws IOException {
		String prjpath = System.getProperty("user.dir");
		XSSFWorkbook workbook = new XSSFWorkbook(prjpath + "/excel/data.xlsx");
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		= sheet.getPhysicalNumberofRows();
		
		System.out.println(x);
		System.out.println(sheet.getRow(1).getCell(1).getStringCellValue(1));
	}

}
