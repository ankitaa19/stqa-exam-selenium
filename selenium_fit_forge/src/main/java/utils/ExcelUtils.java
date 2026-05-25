package utils;

import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;

/**
 * ExcelUtils - Utility for reading and writing Excel files
 * Used for data-driven testing with test data stored in Excel sheets
 */
public class ExcelUtils {

    private static Workbook workbook;
    private static Sheet sheet;

    /**
     * Load Excel file and access specific sheet
     */
    public static void loadExcel(String filePath, String sheetName) throws IOException {
        try {
            FileInputStream fis = new FileInputStream(filePath);
            workbook = WorkbookFactory.create(fis);
            sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new RuntimeException("Sheet '" + sheetName + "' not found in Excel file");
            }
            Log.info("Excel file loaded successfully: " + filePath);
        } catch (IOException e) {
            Log.error("Error loading Excel file: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Get total number of rows in sheet
     */
    public static int getRowCount() {
        return sheet.getLastRowNum() + 1;
    }

    /**
     * Get total number of columns in sheet
     */
    public static int getColumnCount() {
        return sheet.getRow(0).getLastCellNum();
    }

    /**
     * Get cell data by row and column
     */
    public static String getCellData(int rowNum, int colNum) {
        try {
            return sheet.getRow(rowNum).getCell(colNum).getStringCellValue();
        } catch (Exception e) {
            Log.error("Error reading cell data at row " + rowNum + ", column " + colNum);
            return "";
        }
    }

    /**
     * Get numeric cell data
     */
    public static double getNumericCellData(int rowNum, int colNum) {
        try {
            return sheet.getRow(rowNum).getCell(colNum).getNumericCellValue();
        } catch (Exception e) {
            Log.error("Error reading numeric cell data");
            return 0;
        }
    }

    /**
     * Close the workbook
     */
    public static void closeExcel() throws IOException {
        try {
            workbook.close();
            Log.info("Excel file closed");
        } catch (IOException e) {
            Log.error("Error closing Excel file");
            throw e;
        }
    }

}
