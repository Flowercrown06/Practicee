public class hol {
    public static void main(String[] args) {
        int number1= 1;
        int number2= 2;
        int number3= 3;
        float value= 1.367f;
        System.out.printf("%d %d %d", number1, number2, number3);
        System.out.println();
        System.out.printf("%3$d %1$d %2$d", number1, number2, number3);
        System.out.println();
        System.out.printf("%.2f", value);

        System.out.println("\n**************");

        final String s1= "Hello";
        final String s2= " World";
        String s3= s1+s2;
        String s4="Hello World";
        System.out.println(s3==s4);
        System.out.println(s3.equals(s4));


    }
}