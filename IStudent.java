package studentmanagement;

public interface IStudent {
    int getStudentId();
    String getFirstName();
    String getLastName();
    String getLevel();
    boolean isActive();
    void displayStudent();
}
