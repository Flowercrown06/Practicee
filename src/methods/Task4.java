package methods;

public class Task4 {
    //Write a method named isEven that accepts an int argument.
    //The method should return true if the argument is even or false otherwise

    public static boolean isEven(int num) {
       return num%2==0;
    }

    public static void main(String[] args) {
        System.out.println(isEven(6));
        System.out.println(isEven(7));
    }
}
