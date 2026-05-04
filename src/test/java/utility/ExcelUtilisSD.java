package utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtilisSD {

    public static Object[][] getTestData(String filePath, String sheetName) throws IOException {

        FileInputStream fis = new FileInputStream(filePath); // read excel file
        XSSFWorkbook workbook = new XSSFWorkbook(fis); // get workbook
        XSSFSheet sheet = workbook.getSheet(sheetName); // get sheet

        int rows = sheet.getLastRowNum(); // excluding header
        int cols = sheet.getRow(0).getLastCellNum();

        Object[][] data = new Object[rows][cols]; // create object array

        DataFormatter formatter = new DataFormatter();//otherwise for integers like 1234 will be 1234.0

        for (int i = 1; i <= rows; i++) { // start from 1 (skip header)
            for (int j = 0; j < cols; j++) {
                data[i - 1][j] = formatter.formatCellValue(sheet.getRow(i).getCell(j));
            }
        }

        workbook.close();
        fis.close();

        return data;
    }
}
