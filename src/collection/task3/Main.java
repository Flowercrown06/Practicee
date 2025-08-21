package collection.task3;

import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        HashSet<Person> people = new HashSet<>();

        people.add(new Person("Ali", 25));
        people.add(new Person("Nick", 30));
        people.add(new Person("Annie", 28));
        people.add(new Person("Ali", 25));

        System.out.println("HashSet elementləri: " + people);

        Person searchPerson = new Person("Nick", 30);
        if (people.contains(searchPerson)) {
            System.out.println(searchPerson + " HashSet-də mövcuddur.");
        }

        people.remove(new Person("Annie", 28));
        System.out.println("Annie silindikdən sonra HashSet: " + people);
    }
}
