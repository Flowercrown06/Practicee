package collections;

import java.awt.*;
import java.util.ArrayList;
import java.util.LinkedList;

public class ListCreateAndPrint {
    public static void main(String[] args) {
        //ArrayList
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Orange");
        fruits.add("Banana");
        fruits.add("Grape");
        fruits.add("Pear");

        for(String fruit:fruits){
            System.out.println(fruit);
        }
        System.out.println("-------------------");

        //LinkedList
        LinkedList<Integer> numbers = new LinkedList<>();
        for(int i=1; i<=5; i++){
           numbers.add(i);
        }

        for(int num : numbers){
            System.out.println(num);
        }
    }
}
