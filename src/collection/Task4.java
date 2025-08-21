package collection;

import java.util.HashMap;
import java.util.Map;

public class Task4 {
    public static void main(String[] args) {
        HashMap<String, Integer> people = new HashMap<>();

        people.put("Ali", 25);
        people.put("Nick", 30);
        people.put("Annie", 28);

        System.out.println("HashMap elementləri: " + people);

        people.remove("Nick");
        System.out.println("Nick silindikdən sonra: " + people);

        people.put("Ali", 26);
        System.out.println("Ali yaşı yeniləndi: " + people);

        String key = "Annie";
        if (people.containsKey(key)) {
            System.out.println(key + " yaşı: " + people.get(key));
        }

        System.out.println("\nBütün elementlər:");
        for (Map.Entry<String, Integer> entry : people.entrySet()) {
            System.out.println("Ad: " + entry.getKey() + ", Yaş: " + entry.getValue());
        }

        System.out.println("\nforEach ilə:");
        people.forEach((name, age) -> System.out.println(name + " -> " + age));
    }
}
