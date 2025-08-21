package methods;

public class Task1 {
    //Write a Java method to find the smallest number among three numbers
    public static double findSmallestNumber(double firstNumber, double secondNumber, double thirdNumber) {
        double num=0;
        if (firstNumber < secondNumber && firstNumber < thirdNumber) {
            num=firstNumber;
        }
        else if (secondNumber < firstNumber && secondNumber < thirdNumber) {
            num=secondNumber;
        }
        else{
            num=thirdNumber;
        }
        return num;
    }

    public static void main(String[] args) {
        double number= findSmallestNumber(15.5,45,0);
        System.out.println("The smallest number is : "+ number);
    }

}
