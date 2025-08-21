package collections;

import java.util.ArrayList;

public class BasicOperations {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Gulay");
        names.add("Aytach");
        names.add("Gulchin");

        //Add an element at a specific index
        names.add(1,"Narmin");
        System.out.println(names);
        System.out.println("---------");

        //Remove an element by value
        names.remove("Gulay");
        System.out.println(names);

        //Remove an element by index
        names.remove(2);
        System.out.println(names);

        //Check if an element exists
        System.out.println(names.contains("Gulay"));

        //Get the size of the list
        System.out.println(names.size());
    }
}
