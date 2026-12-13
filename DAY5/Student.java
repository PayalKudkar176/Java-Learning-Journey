package DAY5;
import java.util.Scanner;

class MarksException extends Exception {
    MarksException(String msg) {
        super(msg);
    }
}

class Student {
    int marks;

    Student(int marks) {
        this.marks = marks;
    }

    void checkMarks() throws MarksException {
        if (marks < 0 || marks > 100) {
            throw new MarksException("Invalid Marks! Enter marks between 0 and 100.");
        } else {
            System.out.println("Valid Marks: " + marks);
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Marks: ");
        int marks = sc.nextInt();

        Student s = new Student(marks);

        try {
            s.checkMarks();
        }
        catch (MarksException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
