package string_methods_char;

import java.util.Scanner;

public class CaesarEncryption {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Please enter text: ");
        String text=sc.nextLine();
        System.out.println("Result: "+encryptWithCaesarCipher(text));
    }
    public static String encryptWithCaesarCipher(String text){
        StringBuilder encryptedText = new StringBuilder();
        int asciiCode;
        for(char character : text.toCharArray()){
            asciiCode = character - 3 ;
            encryptedText.append((char)(asciiCode));
        }
        return encryptedText.toString();
    }
}
