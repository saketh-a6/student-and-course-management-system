package studentmanagement;

import java.io.*;
import java.util.*;

public class StudentManagementSystem {
    private static final Scanner sc = new Scanner(System.in);
    private static ArrayList<Student> students = new ArrayList<>();
    private static ArrayList<Student_Employee> employees = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("Welcome to Student and Course Management System!\n");

        System.out.print("This system will allow you to manage students. Let's start with the number of students this system will have: ");
        int expected = safeIntInput();
        students.ensureCapacity(expected);

        boolean running = true;
        while (running) {
            System.out.println("\n*** Welcome to Student and Course Management System ***");
            System.out.println("Press '1' for Student Management System (SMS)");
            System.out.println("Press '2' for Course Management System (CMS)");
            System.out.println("Press '0' to exit");

            int choice = safeIntInput();
            switch (choice) {
                case 1 -> smsMenu();
                case 2 -> cmsMenu();
                case 0 -> {
                    System.out.println("Good Bye!!!");
                    running = false;
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
        sc.close();
    }

    private static void smsMenu() {
        while (true) {
            System.out.println("\n*** Welcome to SMS ***");
            System.out.println("Press '1' to add a student");
            System.out.println("Press '2' to activate or deactivate a student");
            System.out.println("Press '3' to display all students");
            System.out.println("Press '4' to search for a student by ID");
            System.out.println("Press '5' to assign on-campus job");
            System.out.println("Press '6' to display all students with on-campus jobs");
            System.out.println("Press '0' to exit SMS");

            int choice = safeIntInput();
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> toggleStudentActive();
                case 3 -> displayAllStudents();
                case 4 -> searchStudent();
                case 5 -> assignJob();
                case 6 -> listJobs();
                case 0 -> { return; }
                default -> System.out.println("Invalid choice – please retry.");
            }
        }
    }

    private static void cmsMenu() {
        while (true) {
            System.out.println("\n*** Welcome to CMS ***");
            System.out.println("Press '1' to add a new course");
            System.out.println("Press '2' to assign student a new course");
            System.out.println("Press '3' to display student with assigned courses");
            System.out.println("Press '0' to exit CMS");

            int choice = safeIntInput();
            switch (choice) {
                case 1 -> addCourse();
                case 2 -> assignCourse();
                case 3 -> listAssignments();
                case 0 -> { return; }
                default -> System.out.println("Invalid choice – please retry.");
            }
        }
    }

    private static void addStudent() {
        System.out.print("Enter first name: ");
        String firstName = sc.nextLine();
        System.out.print("Enter last name: ");
        String lastName = sc.nextLine();
        System.out.print("Enter level of the student: ");
        String level = sc.nextLine();

        int studentId = new Random().nextInt(100);
        students.add(new Student(studentId, firstName, lastName, level));
        System.out.println(firstName + " " + lastName + " has been added as a " + level + " with ID " + studentId);
    }

    private static void toggleStudentActive() {
        System.out.print("Enter the ID for the student you want to activate/deactivate: ");
        int id = safeIntInput();
        for (Student s : students) {
            if (s.getStudentId() == id) {
                System.out.print("Enter 'A' to activate or 'D' to deactivate: ");
                char action = sc.nextLine().trim().toUpperCase().charAt(0);
                if (action == 'A') {
                    s.activate();
                    System.out.println(s.getFirstName() + " " + s.getLastName() + " has been activated");
                } else if (action == 'D') {
                    s.deactivate();
                    System.out.println(s.getFirstName() + " " + s.getLastName() + " has been deactivated");
                } else {
                    System.out.println("Invalid action – please enter 'A' or 'D'.");
                }
                return;
            }
        }
        System.out.println("Student not found.");
    }

    private static void displayAllStudents() {
        students.sort(Comparator.comparing(Student::getFirstName, String.CASE_INSENSITIVE_ORDER));
        try (FileWriter fw = new FileWriter("StudentReport.txt")) {
            for (Student s : students) {
                s.displayStudent();
                fw.write(s.getFirstName() + " " + s.getLastName() + ", ID: " + s.getStudentId() + ", Level: " + s.getLevel() + ", Status: " + (s.isActive() ? "Active" : "Inactive") + "\n");
            }
        } catch (IOException io) {
            System.out.println("Could not write StudentReport.txt – " + io.getMessage());
        }
    }

    private static void searchStudent() {
        System.out.print("Enter the student ID: ");
        int id = safeIntInput();
        for (Student s : students) {
            if (s.getStudentId() == id) {
                s.displayStudent();
                return;
            }
        }
        System.out.println("Student not found.");
    }

    private static void assignJob() {
        System.out.print("Enter student ID: ");
        int id = safeIntInput();
        for (Student s : students) {
            if (s.getStudentId() == id) {
                System.out.print("Enter job (TA or RA): ");
                String job = sc.nextLine();
                System.out.print("Enter job type (Full-time / Part-time): ");
                String type = sc.nextLine();
                employees.add(new Student_Employee(s.getStudentId(), s.getFirstName(), s.getLastName(), s.getLevel(), job, type));
                System.out.println(s.getFirstName() + " " + s.getLastName() + " has been assigned " + type + " " + job + " job");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    private static void listJobs() {
        if (employees.isEmpty()) {
            System.out.println("No on-campus jobs assigned yet.");
            return;
        }
        for (Student_Employee se : employees) {
            se.displayEmployment();
        }
    }

    private static void addCourse() {
        System.out.print("Enter course ID: ");
        int cid = safeIntInput();
        System.out.print("Enter course name: ");
        String name = sc.nextLine();

        File courseFile = new File("Courses.txt");
        try {
            if (!courseFile.exists()) courseFile.createNewFile();

            boolean exists = false;
            try (Scanner reader = new Scanner(courseFile)) {
                while (reader.hasNextLine()) {
                    if (reader.nextLine().startsWith(String.valueOf(cid))) {
                        exists = true; break;
                    }
                }
            }
            if (exists) {
                System.out.println("Course already exists.");
                return;
            }

            try (FileWriter fw = new FileWriter(courseFile, true)) {
                fw.write(cid + " " + name + "\n");
            }
            System.out.println("Confirmation: New course " + cid + " has been added");
        } catch (IOException io) {
            System.out.println("File error while managing Courses.txt – " + io.getMessage());
        }
    }

    private static void assignCourse() {
        System.out.print("Enter student ID: ");
        int sid = safeIntInput();
        System.out.print("Enter course ID: ");
        int cid = safeIntInput();

        try (FileWriter fw = new FileWriter("CourseAssignment.txt", true)) {
            fw.write(sid + ": " + cid + "\n");
            System.out.println("Confirmation: Student " + sid + " has been assigned course " + cid);
        } catch (IOException io) {
            System.out.println("Could not write CourseAssignment.txt – " + io.getMessage());
        }
    }

    private static void listAssignments() {
        File file = new File("CourseAssignment.txt");
        if (!file.exists()) {
            System.out.println("No course assignments found.");
            return;
        }
        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
        } catch (IOException io) {
            System.out.println("Error reading CourseAssignment.txt – " + io.getMessage());
        }
    }

    private static int safeIntInput() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException nfe) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
