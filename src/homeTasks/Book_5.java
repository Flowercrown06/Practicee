package homeTasks;
//5. Use of this Keyword
public class Book_5 {
    private String title;
    private  String author;
    private double price;

    public Book_5(){
        title=" ";
        author=" ";
        price=0.0;
    }

    public Book_5(String title, String author ) {
        this.title = title;
        this.author = author;
        price = 10.00;
    }

    public Book_5(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
}
