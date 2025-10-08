package studentmanagement;

public class Student_Employee extends Student {
    private String employmentType;
    private String job;

    public Student_Employee(int studentId, String firstName, String lastName, String level, String job, String employmentType) {
        super(studentId, firstName, lastName, level);
        this.job = job;
        this.employmentType = employmentType;
    }

    public void displayEmployment() {
        System.out.println(getFirstName() + " " + getLastName());
        System.out.println("ID – " + getStudentId());
        System.out.println(employmentType + " " + job);
    }
}

