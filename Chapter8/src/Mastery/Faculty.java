package Mastery;

public class Faculty extends UEmployee {
    private String department;

    // Constructor
    public Faculty(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public String toString() {
        return super.toString() + ", Department: " + department;
    }
}
