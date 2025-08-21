package mentor_lesson9;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Util util = new Util();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Book Management Menu ---");
            System.out.println();
            System.out.println("1. Add a book");
            System.out.println("2. Search book by title");
            System.out.println("3. Sort books by year");
            System.out.println("4. Find books by author");
            System.out.println("5. Show author's book count");
            System.out.println("6. Export books to file");
            System.out.println("7. Import books from file");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        try {
                            System.out.print("Enter book ID: ");
                            int id = Integer.parseInt(scanner.nextLine());
                            System.out.print("Enter book title: ");
                            String title = scanner.nextLine();
                            System.out.print("Enter book author: ");
                            String author = scanner.nextLine();
                            System.out.print("Enter publication year: ");
                            int year = Integer.parseInt(scanner.nextLine());

                            util.addBook(new Book(id, title, author, year));
                        } catch (NumberFormatException e) {
                            System.out.println("Error: Please enter valid numeric values for ID and year.");
                        }
                        break;

                    case "2":
                        System.out.print("Enter title to search: ");
                        String searchTitle = scanner.nextLine();
                        try {
                            util.searchByTitle(searchTitle);
                        } catch (BookNotFoundException e) {
                            System.out.println(e.getMessage());
                        }
                        break;

                    case "3":
                        util.sortByYear();
                        break;

                    case "4":
                        System.out.print("Enter author name: ");
                        String searchAuthor = scanner.nextLine();
                        util.findBooksByAuthor(searchAuthor);
                        break;

                    case "5":
                        System.out.print("Enter author name: ");
                        String countAuthor = scanner.nextLine();
                        util.printAuthorBookCount(countAuthor);
                        break;

                    case "6":
                        System.out.print("Enter filename to export: ");
                        String exportFile = scanner.nextLine();
                        util.exportToFile(exportFile);
                        break;

                    case "7":
                        System.out.print("Enter filename to import: ");
                        String importFile = scanner.nextLine();
                        util.importFromFile(importFile);
                        break;

                    case "0":
                        System.out.println("Exiting program.");
                        scanner.close();
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}


