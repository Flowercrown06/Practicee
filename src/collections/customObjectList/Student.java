package collections.customObjectList;

public class Student {
    String name;
    int age;
    double grade;

    public Student(String name,int age, double grade){
        this.name= name;
        this.age= age;
        this.grade= grade;
    }

    public String printInfo(){
        return "Name : " + name + ", Age: " + age + ", Grade: " + grade;
    }
}
