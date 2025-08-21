import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelExportExample {
    public static void main(String[] args) {
        // Yeni workbook (Excel faylı)
        Workbook workbook = new XSSFWorkbook();

        // Sheet yarat
        Sheet sheet = workbook.createSheet("Employees");

        // Başlıq satırı
        Row headerRow = sheet.createRow(0);
        String[] columns = {"ID", "Name", "Department", "Salary"};
        for (int i = 0; i < columns.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(columns[i]);
        }

        // Məlumat satırları
        Object[][] employeeData = {
                {1, "Alice", "IT", 7000},
                {2, "Bob", "HR", 5000},
                {3, "Charlie", "Finance", 6000}
        };

        int rowNum = 1;
        for (Object[] emp : employeeData) {
            Row row = sheet.createRow(rowNum++);
            for (int i = 0; i < emp.length; i++) {
                Cell cell = row.createCell(i);
                if (emp[i] instanceof String) {
                    cell.setCellValue((String) emp[i]);
                } else if (emp[i] instanceof Integer) {
                    cell.setCellValue((Integer) emp[i]);
                }
            }
        }

        // Excel faylını yadda saxla
        try (FileOutputStream fileOut = new FileOutputStream("employees.xlsx")) {
            workbook.write(fileOut);
            System.out.println("Excel faylı yaradıldı!");
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                workbook.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
