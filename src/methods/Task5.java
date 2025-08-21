package methods;

import java.util.Scanner;

public class Task5 {
    //Write a Java program that implements a calculator using methods.
    public static double add(double num1, double num2) {
        return num1 + num2;
    }
    public static double subtract(double num1, double num2) {
        return num1 - num2;
    }
    public static double multiply(double num1, double num2) {
        return num1 * num2;
    }
    public static double divide(double num1, double num2) {
        if (num2 == 0) {
            System.out.println("U can't divide by zero");
            return 0;
        }
        return num1 / num2;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter first number: ");
        double number1 = sc.nextDouble();
        System.out.print("Enter second number: ");
        double number2 = sc.nextDouble();
        System.out.print("Enter an operator (+, -, *, /) ");
        String operator = sc.next();

        double output= switch (operator) {
            case "+" -> add(number1, number2);
            case "-" -> subtract(number1, number2);
            case "*" -> multiply(number1, number2);
            case "/" -> divide(number1, number2);
            default -> {
                System.out.println("Unknown operator");
                yield  0;
            }
        };
        System.out.println(output);
    }
}
