// Employee.java
public class Employee extends Person {
    private String employeeId;
    private String position;
    private double salary;

    // Default constructor
    public Employee() {
        super();
        this.employeeId = "";
        this.position = "";
        this.salary = 0.0;
    }

    // Parameterized constructor
    public Employee(String name, int age, String email, String employeeId, String position, double salary) {
        super(name, age, email);
        this.employeeId = employeeId;
        this.position = position;
        this.salary = salary;
    }

    // Getters and setters
    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return super.toString() + ", Employee ID: " + employeeId + ", Position: " + position + ", Salary: $" + salary;
    }
}