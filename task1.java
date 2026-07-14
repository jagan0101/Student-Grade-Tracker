import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double grade;

    public Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        
        System.out.println("--- Student Grade Management System ---");

        while (true) {
            System.out.print("Enter student name (or type 'done' to finish): ");
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("done")) break;

            try {
                System.out.print("Enter grade for " + input + ": ");
                double grade = Double.parseDouble(scanner.nextLine());
                students.add(new Student(input, grade));
            } catch (NumberFormatException e) {
                System.out.println("Invalid grade. Please enter a number.");
            }
        }

        if (students.isEmpty()) {
            System.out.println("No data entered.");
               return;
        }
        // Calculations for statistics
        double total = 0;
        Student highest = students.get(0);
        Student lowest = students.get(0);

        for (Student s : students) {
            total += s.grade;
            if (s.grade > highest.grade) highest = s;
            if (s.grade < lowest.grade) lowest = s;
        }

        double average = total / students.size();

        // Display Summary Report
        System.out.println("\n--- Summary Report ---");
        System.out.printf("%-15s | %-10s%n", "Student Name", "Grade");
        System.out.println("-----------------------------");
        for (Student s : students) {
            System.out.printf("%-15s | %-10.2f%n", s.name, s.grade);
        }

        System.out.println("\n--- Statistics ---");
        System.out.printf("Average Score: %.2f%n", average);
        System.out.printf("Highest Score: %.2f (%s)%n", highest.grade, highest.name);
        System.out.printf("Lowest Score:  %.2f (%s)%n", lowest.grade, lowest.name);

        scanner.close();
    }
}
