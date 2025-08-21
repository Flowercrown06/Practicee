package mentor_lesson7;

import java.util.ArrayList;
import java.util.List;

public class Order {
   private Customer customer;
   private int bookCount=0;
   private List<Book> books= new ArrayList<>();



    public Order(Customer customer) {
        this.customer = customer;
    }

    public void addBook(Book book){
        if(bookCount<5){
            books.add(book);
            bookCount++;
        }
        else {
            throw new IllegalArgumentException("Cannot add more than 5 books.");
        }
    }

    public double getTotalPrice(){
        double total = 0;
        for(Book book: books){
            total+=book.getPrice();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Order{" +
                "customer=" + customer +
                ", books=" + books +
                '}';
    }

    public void printOrderDetails(){
        customer.printInfo();
        for (Book book : books) {
            book.printInfo();
        }
        System.out.printf("Total Price: %.2f%n", getTotalPrice());
    }
}
