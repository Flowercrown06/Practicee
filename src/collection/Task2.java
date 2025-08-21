package collection;
import java.util.HashSet;
import java.util.Iterator;

public class Task2 {
    public static void main(String[] args) {
        HashSet<String> names = new HashSet<>();

        names.add("Ali");
        names.add("Nick");
        names.add("Annie");
        names.add("Diana");

        System.out.println("Iterator ilə çap:");
        Iterator<String> iterator = names.iterator();
        while (iterator.hasNext()) {
            String name = iterator.next();
            System.out.println(name);
        }

        System.out.println("\nFor-each ilə çap:");
        for (String name : names) {
            System.out.println(name);
        }
    }
}

