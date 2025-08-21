package collections.customObjectList;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("Ayan",18,80.5));
        students.add(new Student("Narmin",17,94.5));
        students.add(new Student("Nigar",20,75.0));

        for(Student student: students){
            System.out.println(student.printInfo());
        }

    }
}
