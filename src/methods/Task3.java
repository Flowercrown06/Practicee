package methods;

public class Task3 {
    //Write a Java method to compute the average of three numbers
    public static double computeAverage(double num1, double num2, double num3) {
        return (num1 + num2 + num3)/3;
    }
    public static void main(String[] args) {
        double average = computeAverage(7,8,6);
        System.out.println("Average: " + average);
    }
}
