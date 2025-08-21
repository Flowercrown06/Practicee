package methods;

import java.util.Scanner;

public class Task6 {
    // Write validation using a method
    public static String validator(String text){
        String output="";
        if(text.length()>=3 && text.length()<=8){
            output="Metn is okay";
        }
        else{
            output="Metn is not okay";
        }
        return output;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter ur text: ");
        String text = sc.next();
        System.out.println(validator(text));
    }
}
