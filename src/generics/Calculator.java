package generics;

public class Calculator<T extends Number> {
    public double doubleValue(T num){
        return num.doubleValue();
    }

    public static void main(String[] args) {
        Calculator <Integer> cal = new Calculator<>();
        System.out.println(cal.doubleValue(10));

    }

}
