package homeTasks;
//8. Calculate Area Using Constructor
public class Rectangle_8 {
    private double length;
    private double breadth;

    public Rectangle_8(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public double calculateArea() {
        double area = length * breadth;
        return area;
    }
}
