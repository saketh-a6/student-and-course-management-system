package studentmanagement;

public class Student implements IStudent {
    private int studentId;
    private String firstName;
    private String lastName;
    private String level;
    private boolean active;

    public Student(int studentId, String firstName, String lastName, String level) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.level = level;
        this.active = true;
    }

    public int getStudentId() { return studentId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getLevel() { return level; }
    public boolean isActive() { return active; }
    public void deactivate() { this.active = false; }
    public void activate() { this.active = true; }
    public void displayStudent() {
        System.out.println(firstName + " " + lastName);
        System.out.println("ID: " + studentId);
        System.out.println("Level: " + level);
        System.out.println("Status: " + (active ? "Active" : "Inactive"));
    }
}