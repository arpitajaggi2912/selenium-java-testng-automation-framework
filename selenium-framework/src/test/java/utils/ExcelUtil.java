package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

    private static Workbook workbook;
    private static Sheet sheet;

    private static final String TEST_DATA_PATH =
            System.getProperty("user.dir")
            + "/src/test/resources/testdata/LoginData.xlsx";

    public static Object[][] getTestData(String sheetName) {

        try {
            FileInputStream fis = new FileInputStream(new File(TEST_DATA_PATH));
            workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read Excel file");
        }

        int rows = sheet.getPhysicalNumberOfRows();
        int cols = sheet.getRow(0).getLastCellNum();

        Object[][] data = new Object[rows - 1][cols];

        for (int i = 1; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                data[i - 1][j] = sheet.getRow(i).getCell(j).toString();
            }
        }

        return data;
    }
}
