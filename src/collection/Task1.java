package collection;

import java.util.HashSet;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        HashSet<Integer> numbers = new HashSet<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        System.out.println("HashSet elementləri: " + numbers);

        Scanner sc = new Scanner(System.in);

        System.out.println("Axtardiginiz ededi daxil edin ");
        int searchedNumber = sc.nextInt();
        if (numbers.contains(searchedNumber)) {
            System.out.println(searchedNumber + " HashSet-də mövcuddur.");
        } else {
            System.out.println(searchedNumber + " HashSet-də mövcud deyil.");
        }

        numbers.remove(20);
        System.out.println("20 silindikdən sonra HashSet: " + numbers);

        System.out.println("HashSet-dəki bütün elementlər:");
        for (Integer num : numbers) {
            System.out.println(num);
        }
    }
}

