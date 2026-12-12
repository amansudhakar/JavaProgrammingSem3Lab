import java.util.Scanner;

class Student {
    private String usn, name;
    void accept(String u, String n) { usn = u; name = n; }
    void display() { System.out.println("USN: " + usn + "  Name: " + name); }
}

public class Lab01_Student {
    public static void main(String[] args) {
        System.out.println("Name: Aman Sudhakar");
        System.out.println("USN: 1WN25CS032");
        Student[] students = {
            new Student(), new Student()
        };
        students[0].accept("1WN25CS078", "AjAY dEVerakonda");
        students[1].accept("1WN25CS079", "ANU");
        System.out.println("\nStudent details:");
        for (Student s : students) s.display();
    }
}