import java.util.Scanner;
import java.util.InputMismatchException;

class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}

class Student {
    private int rollNumber;
    private String studentName;
    private int[] marks;

    public Student(int rollNumber, String studentName, int[] marks) {
        this.rollNumber = rollNumber;
        this.studentName = studentName;
        this.marks = marks;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void validateMarks() throws InvalidMarksException {
        if (marks == null || marks.length != 3) {
            throw new InvalidMarksException("Missing marks data.");
        }
        for (int i = 0; i < 3; i++) {
            int m = marks[i];
            if (m < 0 || m > 100) {
                throw new InvalidMarksException("Invalid marks for subject " + (i + 1) + ": " + m);
            }
        }
    }

    public double calculateAverage() {
        int sum = 0;
        for (int m : marks) sum += m;
        return sum / 3.0;
    }

    public void displayResult() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Student Name: " + studentName);
        System.out.print("Marks: ");
        for (int m : marks) {
            System.out.print(m + " ");
        }
        System.out.println();
        double avg = calculateAverage();
        System.out.println("Average: " + avg);
        System.out.println("Result: " + (isPass() ? "Pass" : "Fail"));
    }

    private boolean isPass() {
        for (int m : marks) {
            if (m < 33) return false;
        }
        return true;
    }
}

public class ResultManager {
    private Student[] students;
    private int count;
    private Scanner scanner;

    public ResultManager() {
        students = new Student[100];
        count = 0;
        scanner = new Scanner(System.in);
    }

    public void addStudent() throws InvalidMarksException {
        System.out.print("Enter Roll Number: ");
        int roll = readIntStrict();
        System.out.print("Enter Student Name: ");
        String name = readLineStrict();
        int[] marks = new int[3];
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = readIntStrict();
        }
        Student s = new Student(roll, name, marks);
        s.validateMarks();
        if (count >= students.length) {
            throw new InvalidMarksException("Student storage full.");
        }
        students[count++] = s;
        System.out.println("Student added successfully. Returning to main menu ...");
    }

    public void showStudentDetails() {
        System.out.print("Enter Roll Number to search: ");
        int roll = readIntStrict();
        Student s = findByRoll(roll);
        if (s == null) {
            System.out.println("No student found with roll number: " + roll);
        } else {
            s.displayResult();
            System.out.println("Search completed.");
        }
    }

    public void mainMenu() {
        System.out.println("Student Result Management System =====");
        boolean running = true;
        try {
            while (running) {
                System.out.println("1. Add Student");
                System.out.println("2. Show Student Details");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");
                int choice = readIntStrict();
                try {
                    switch (choice) {
                        case 1:
                            try {
                                addStudent();
                            } catch (InvalidMarksException e) {
                                System.out.println("Error: " + e.getMessage());
                                System.out.println("Returning to main menu ...");
                            }
                            break;
                        case 2:
                            showStudentDetails();
                            break;
                        case 3:
                            running = false;
                            break;
                        default:
                            System.out.println("Invalid choice.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Error: Input mismatch.");
                    consumeLine();
                } catch (NullPointerException e) {
                    System.out.println("Error: Missing data encountered.");
                }
                System.out.println();
            }
        } finally {
            System.out.println("Exiting program. Thank you!");
            scanner.close();
        }
    }

    private Student findByRoll(int roll) {
        for (int i = 0; i < count; i++) {
            if (students[i].getRollNumber() == roll) return students[i];
        }
        return null;
    }

    private int readIntStrict() {
        while (true) {
            try {
                int v = scanner.nextInt();
                consumeLine();
                return v;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid integer.");
                consumeLine();
                System.out.print("Try again: ");
            }
        }
    }

    private String readLineStrict() {
        String line = scanner.nextLine().trim();
        while (line.isEmpty()) {
            System.out.print("Input cannot be empty. Try again: ");
            line = scanner.nextLine().trim();
        }
        return line;
    }

    private void consumeLine() {
        scanner.nextLine();
    }

    public static void main(String[] args) {
        new ResultManager().mainMenu();
    }
}
