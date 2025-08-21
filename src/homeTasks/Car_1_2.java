package homeTasks;
//1,2. Create a Simple Class and Multiple Constructors
public class Car_1_2 {
    private String make;
    private String model;
    private int year;

    public Car_1_2(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public Car_1_2(String make, String model) {
        this.make = make;
        this.model = model;
        year=2020;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public void displayInfo(){
        System.out.println("Make is " + make +
                " model is " + model +
                " year is " + year );
    }
}
