 package mentor_lesson7;

public class User {
    private String  name;
    private String surname;

    public User(String name, String surname){
        this.name = name;
        this.surname= surname;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public void printInfo(){
        System.out.println("Name: " + name + "Surname: " + surname);
    }
}
