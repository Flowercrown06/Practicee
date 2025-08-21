package mentor_lesson5_2;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.FileInputStream;
import java.util.Scanner;

public class PersonService {
    private Scanner sc = new Scanner(System.in);

    public void register() {
        int count = requireInt("How many people do you want to register?");
        for (int i = 0; i < count; i++) {
            System.out.println("\n--- Registration " + (i + 1) + " ---");
            PersonConfig.people.add(createPerson());
        }
        System.out.println(" Registration completed.");
    }


    public void showAll() {
        if (PersonConfig.people.isEmpty()) {
            System.out.println("No people registered yet.");
            return;
        }
        System.out.println("\n--- People List ---");
        for (Person p : PersonConfig.people) {
            System.out.println(p);
        }
    }


    public void update() {
        if (PersonConfig.people.isEmpty()) {
            System.out.println("No people to update.");
            return;
        }

        int id = requireInt("Enter the ID of the person you want to update:");
        Person personToUpdate = null;

        for (Person p : PersonConfig.people) {
            if (p.getId() == id) {
                personToUpdate = p;
                break;
            }
        }

        if (personToUpdate == null) {
            System.out.println("Person not found with this ID.");
            return;
        }

        int subMenu = requireInt("""
        Select update type:
        1. Full Update
        2. Partial Update
        """);

        switch (subMenu) {
            case 1 -> {
                personToUpdate.setName(requireText("Enter new name:"));
                personToUpdate.setSurname(requireText("Enter new surname:"));
                personToUpdate.setAge(requireInt("Enter new age:"));
                System.out.println("Full update completed.");
            }
            case 2 -> {
                boolean done = false;
                while (!done) {
                    int choice = requireInt("""
                    Select field to update:
                    1. Name
                    2. Surname
                    3. Age
                    4. Finish updating
                    """);

                    switch (choice) {
                        case 1 -> personToUpdate.setName(requireText("Enter new name:"));
                        case 2 -> personToUpdate.setSurname(requireText("Enter new surname:"));
                        case 3 -> personToUpdate.setAge(requireInt("Enter new age:"));
                        case 4 -> {
                            done = true;
                            System.out.println("Partial update finished.");
                        }
                        default -> System.out.println("Invalid choice, try again.");
                    }
                }
            }
            default -> System.out.println("Invalid update option selected.");
        }
    }


    public void find() {
        if (PersonConfig.people.isEmpty()) {
            System.out.println("No people registered yet.");
            return;
        }

        String menu = """
                1 -> by id
                2 -> by name
                3 -> by surname
                4 -> by age
                """;
        System.out.println(menu);
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1 -> findById();
            case 2 -> findByName();
            case 3 -> findBySurname();
            case 4 -> findByAge();
            default -> System.out.println("Invalid choice");
        }
    }

    private void findById() {
        int id = requireInt("Enter ID:");
        boolean found = false;
        for (Person p : PersonConfig.people) {
            if (p.getId() == id) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) System.out.println("Not found.");
    }

    private void findByName() {
        String name = requireText("Enter name:");
        boolean found = false;
        for (Person p : PersonConfig.people) {
            if (p.getName().startsWith(name)) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) System.out.println("Not found.");
    }

    private void findBySurname() {
        String surname = requireText("Enter surname:");
        boolean found = false;
        for (Person p : PersonConfig.people) {
            if (p.getSurname().startsWith(surname)) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) System.out.println("Not found.");
    }

    private void findByAge() {
        int age = requireInt("Enter age:");
        boolean found = false;
        for (Person p : PersonConfig.people) {
            if (p.getAge() == age) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) System.out.println("Not found.");
    }

    public void exit() {
        System.out.println("Exiting...");
        sc.close();
        System.exit(0);
    }


    private String requireText(String message) {
        System.out.println(message);
        return sc.nextLine();
    }

    private int requireInt(String message) {
        System.out.println(message);
        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }

    private Person createPerson() {
        int id = requireInt("Enter ID:");
        String name = requireText("Enter name:");
        String surname = requireText("Enter surname:");
        int age = requireInt("Enter age:");
        return new Person(id, name, surname, age);
    }
    //-----------------------------------


    public void exportToExcel(String fileName) {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("People");

        Row headerRow = sheet.createRow(0);
        String[] columns = {"ID", "Name", "Surname", "Age"};
        for (int i = 0; i < columns.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(columns[i]);
            CellStyle style = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            style.setFont(font);
            cell.setCellStyle(style);
        }

        int rowNum = 1;
        for (Person p : PersonConfig.people) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(p.getId());
            row.createCell(1).setCellValue(p.getName());
            row.createCell(2).setCellValue(p.getSurname());
            row.createCell(3).setCellValue(p.getAge());
        }

        for (int i = 0; i < columns.length; i++) {
            sheet.autoSizeColumn(i);
        }

        try (FileOutputStream fileOut = new FileOutputStream(fileName)) {
            workbook.write(fileOut);
            System.out.println("Excel faylı yaradıldı: " + fileName);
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




    public void importFromExcel(String fileName) {
        try (FileInputStream fis = new FileInputStream(fileName);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            PersonConfig.people.clear();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                int id = (int) row.getCell(0).getNumericCellValue();
                String name = row.getCell(1).getStringCellValue();
                String surname = row.getCell(2).getStringCellValue();
                int age = (int) row.getCell(3).getNumericCellValue();

                Person p = new Person(id, name, surname, age);
                PersonConfig.people.add(p);
            }

            System.out.println("Excel faylı import olundu: " + fileName);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
