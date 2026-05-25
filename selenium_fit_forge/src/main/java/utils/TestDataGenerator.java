package utils;

import java.io.File;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * TestDataGenerator - Utility to generate sample test data Excel file
 * Run this as a standalone Java program to create TestData.xlsx
 *
 * Usage: java -cp target/classes utils.TestDataGenerator
 */
public class TestDataGenerator {

    public static void main(String[] args) {
        try {
            System.out.println("Generating test data file...");

            String testDataPath = System.getProperty("user.dir") + "/testdata/TestData.xlsx";
            Workbook workbook = new XSSFWorkbook();

            // Create LoginData sheet
            Sheet loginSheet = workbook.createSheet("LoginData");
            createLoginDataSheet(loginSheet);

            // Create FitnessData sheet
            Sheet fitnessSheet = workbook.createSheet("FitnessData");
            createFitnessDataSheet(fitnessSheet);

            // Create DietData sheet
            Sheet dietSheet = workbook.createSheet("DietData");
            createDietDataSheet(dietSheet);

            // Write to file
            File file = new File(testDataPath);
            file.getParentFile().mkdirs();

            try (FileOutputStream fos = new FileOutputStream(file)) {
                workbook.write(fos);
                workbook.close();
                System.out.println("✅ Test data file created successfully at: " + testDataPath);
            }

        } catch (Exception e) {
            System.err.println("❌ Error creating test data file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void createLoginDataSheet(Sheet sheet) {
        // Headers
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("Email");
        headerRow.createCell(1).setCellValue("Password");

        // Test data rows
        String[][] data = {
            {"testuser@fitforge.com", "TestPassword123!"},
            {"user1@fitforge.com", "Password123!"},
            {"user2@fitforge.com", "Password456!"},
            {"invalid@fitforge.com", "WrongPassword"},
            {"notexist@fitforge.com", "AnyPassword123"}
        };

        for (int i = 0; i < data.length; i++) {
            Row row = sheet.createRow(i + 1);
            row.createCell(0).setCellValue(data[i][0]);
            row.createCell(1).setCellValue(data[i][1]);
        }

        sheet.autoSizeColumn(0);
        sheet.autoSizeColumn(1);
    }

    private static void createFitnessDataSheet(Sheet sheet) {
        // Headers
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("Module");
        headerRow.createCell(1).setCellValue("Goal");

        // Test data rows
        String[][] data = {
            {"Weight Loss", "Lose 10 pounds"},
            {"Muscle Gain", "Gain 15 pounds of muscle"},
            {"Core Strength", "Improve core strength"},
            {"Flexibility", "Improve flexibility"},
            {"Endurance", "Build endurance"}
        };

        for (int i = 0; i < data.length; i++) {
            Row row = sheet.createRow(i + 1);
            row.createCell(0).setCellValue(data[i][0]);
            row.createCell(1).setCellValue(data[i][1]);
        }

        sheet.autoSizeColumn(0);
        sheet.autoSizeColumn(1);
    }

    private static void createDietDataSheet(Sheet sheet) {
        // Headers
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("PlanType");
        headerRow.createCell(1).setCellValue("MealsCount");

        // Test data rows
        String[][] data = {
            {"Weight Loss", "3"},
            {"Muscle Gain", "4"},
            {"Maintenance", "3"},
            {"Calorie Deficit", "3"},
            {"High Protein", "4"}
        };

        for (int i = 0; i < data.length; i++) {
            Row row = sheet.createRow(i + 1);
            row.createCell(0).setCellValue(data[i][0]);
            row.createCell(1).setCellValue(data[i][1]);
        }

        sheet.autoSizeColumn(0);
        sheet.autoSizeColumn(1);
    }

}
