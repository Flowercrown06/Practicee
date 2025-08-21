package mentor_lesson5_2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PersonService personService = new PersonService();

        while (true) {
            System.out.println("\nWhat do you want to do?");
            System.out.println("""
                    1 -> Registration
                    2 -> Show all
                    3 -> Search
                    4 -> Update
                    5 -> personService.exportToExcel("people.xlsx")
                    6 -> personService.importFromExcel("people.xlsx")
                    7 -> personService.exit()
                    """);

            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> personService.register();
                case 2 -> personService.showAll();
                case 3 -> personService.find();
                case 4 -> personService.update();
                case 5 -> personService.exportToExcel("people.xlsx");
                case 6 -> personService.importFromExcel("people.xlsx");
                case 7 -> personService.exit();
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}

