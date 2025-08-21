package doublyLinkedList;

public class Node {
    Customer head = null;
    Customer tail = null;
    public void addHead(int age, String name, int budget){
        Customer c = new Customer(age, name, budget);
        if(head == null){
            head = tail  = c;
        }else{
            c.next = head;
            head.prev = c;
            head = c;
        }
    }

    public void addTail(int age, String name, int budget){
        Customer c = new Customer(age, name, budget);
        if(head == null){
            head = tail  = c;
        }else{
            tail.next = c;
            c.prev = tail;
            tail=c;
        }
    }

    public void removeHead() {
        if (head == null) {
            System.out.println("Siyahi bosdur");
        } else {
            if (head.next == null) {
                System.out.println(head.name + " silindi");
                head = tail = null;
            } else {
                head = head.next;
                head.prev = null;
            }
        }
    }

    public void removeTail() {
        if (head == null) {
            System.out.println("Siyahi bosdur");
        } else {
            if (tail.prev == null) {
                System.out.println(head.name + " silindi");
                tail = head = null;
            } else {
                tail = tail.prev;
                tail.next = null;
            }
        }
    }
    public void show(){
        Customer temp = head;
        if(head==null){
            System.out.println("bosdur");
        }
        else{
            while(temp != null){
                System.out.println("Ad: " + temp.name + " Yas: " + temp.age + " Budce: " + temp.budget);
                temp = temp.next;
            }
        }

    }
}
