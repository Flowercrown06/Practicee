package mentor_lesson7;

public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer("Ali", "Vəliyev");

        Book book1 = new Book("Java Basics", "John Doe", 20);
        Book book2 = new Book("OOP Guide", "Jane Smith", 25);

        Order order = new Order(customer);
        order.addBook(book1);
        order.addBook(book2);

        order.printOrderDetails();
    }

}
