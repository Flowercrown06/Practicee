package homeTasks;
//9. Pass Object to Method
public class Employee_9 {
    private String name;
    private double salary;

    public Employee_9 compareSalary(Employee_9 e){
        if(e.salary > this.salary) return e;
        return this;
    }
}
