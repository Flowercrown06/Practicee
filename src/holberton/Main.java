package holberton;
public class Main {

    public static void main(String[] args) throws MyArithmeticException {
        try {
            int result = 5 / 0;
            System.out.println("Result: " + result);

        }
        finally {
            System.out.println("Finally block is always executed");
        }
    }
}