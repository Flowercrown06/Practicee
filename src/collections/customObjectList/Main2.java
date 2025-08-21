package collections.customObjectList;
import java.util.LinkedList;

public class Main2 {

    public static void main(String[] args) {
        LinkedList<Student> students = new LinkedList<>();
        students.add(new Student("Ayan",18,80.5));
        students.add(new Student("Narmin",17,94.5));
        students.add(new Student("Nigar",20,75.0));

        System.out.println(searchStudentByName(students,"Ayan"));
        System.out.println(searchStudentByName(students,"Ayxhan"));
    }
    public static String searchStudentByName(LinkedList<Student> list, String searchName) {
        for (Student student : list) {
            if (student.name.equalsIgnoreCase(searchName)) {
                return student.printInfo();
            }
        }
        throw new StudentNotFoundException(searchName + "' not found.");

    }
}
