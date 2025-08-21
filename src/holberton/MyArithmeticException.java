package holberton;

public class MyArithmeticException extends Exception{
    private static final long serialVersionUID = 1L;

    public MyArithmeticException(String msg) {
        super(msg);
    }

    public MyArithmeticException(String msg, Throwable cause) {
        super(msg, cause);
    }

}
