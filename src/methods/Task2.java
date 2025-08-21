package methods;

public class Task2 {
    //Write a Java method to count all vowels in a string
    public static int countAllVowels(String str){
        String vowels = "aıoueəiöüAIOUEƏİÖÜ";
        int count=0;
        for (int i = 0; i < str.length(); i++) {
            for (int j = 0; j < vowels.length(); j++) {
                if (str.charAt(i) == vowels.charAt(j)) {
                    count++;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int count=countAllVowels("Hello everyone");
        System.out.println("Number of vowels: "+ count);
    }

}
