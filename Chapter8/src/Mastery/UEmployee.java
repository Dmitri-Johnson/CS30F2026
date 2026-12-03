package Mastery;

public class UEmployee 
{
	
    private String name;
    private double salary;

    // Constructor
    public UEmployee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public String toString() {
        return name + ", Salary: " + salary;
    }
}
