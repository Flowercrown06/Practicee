package doublyLinkedList;

public class Customer {
    public int age;
    public String name;
    public int budget;
    public Customer next;
    public Customer prev;
    public Customer(int age, String name, int budget){
        this.age = age;
        this.name = name;
        this.budget = budget;
        this.next = null;
        this.prev = null;
    }
}
