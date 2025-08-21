package mentor_lesson9;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class Util {
    private List<Book> books = new ArrayList<>();
    private Set<Integer> ids = new HashSet<>();
    private Map<String, Integer> bookCount = new HashMap<>();

    public void addBook(Book book) {
        if (ids.contains(book.getId())) {
            throw new RuntimeException("The book with this ID is already available.");
        }
        books.add(book);
        ids.add(book.getId());
        bookCount.put(book.getAuthor(), bookCount.getOrDefault(book.getAuthor(), 0) + 1);
        System.out.println("The book was added: " + book.getTitle() + ", " + book.getAuthor() + ", " + book.getYear());
    }

    public void searchByTitle(String title) throws BookNotFoundException {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                System.out.println("Search result: " + book.getTitle() + " - " + book.getAuthor());
                return;
            }
        }
        throw new BookNotFoundException("Book not found with title: " + title);
    }

    public void sortByYear() {
        books.sort(Comparator.comparingInt(Book::getYear));
        System.out.println("Books sorted by year of publication:");
        for (Book b : books) {
            System.out.println(b);
        }
    }

    public void findBooksByAuthor(String author) {
        boolean found = false;
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println(author + " doesn't have any books");
        }
    }

    public void printAuthorBookCount(String author) {
        int count = bookCount.getOrDefault(author, 0);
        System.out.println(author + " has " + count + " books");
    }

    public void exportToFile(String filename) {
        if (books.isEmpty()) {
            throw new EmptyArrayException("No books available to export!");
        }

        try (FileWriter writer = new FileWriter(filename)) {
            for (Book book : books) {
                writer.write(book.getId() + "," + book.getTitle() + "," + book.getAuthor() + "," + book.getYear() + "\n");
            }
            System.out.println("Books exported to " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void importFromFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    Book book = new Book(Integer.parseInt(parts[0]), parts[1], parts[2], Integer.parseInt(parts[3]));
                    addBook(book);
                }
            }
            System.out.println("Books imported from " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}