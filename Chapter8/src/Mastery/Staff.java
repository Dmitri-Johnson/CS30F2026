package Mastery;

public class Staff extends UEmployee {
    private String jobTitle;

    // Constructor
    public Staff(String name, double salary, String jobTitle) {
        super(name, salary);
        this.jobTitle = jobTitle;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String toString() {
        return super.toString() + ", Job Title: " + jobTitle;
    }
}
