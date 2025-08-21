package mentor_lesson7;

public class Customer extends User{
    public Customer(String name, String surname) {
        super(name, surname);
    }

    @Override
    public void printInfo() {
        System.out.println("Cusomer: " + getName() + " " + getSurname());
    }
}
