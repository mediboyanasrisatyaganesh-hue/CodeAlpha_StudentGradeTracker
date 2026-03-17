import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double grade;

    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("=== Student Grade Tracker ===");
        System.out.print("Enter number of students: ");
        
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input.");
            return;
        }

        int n = scanner.nextInt();
        scanner.nextLine(); 

        for (int i = 0; i < n; i++) {
            System.out.print("Enter name: ");
            String name = scanner.nextLine();
            System.out.print("Enter grade: ");
            double grade = scanner.nextDouble();
            scanner.nextLine();
            students.add(new Student(name, grade));
        }

        if (students.size() > 0) {
            double sum = 0;
            Student top = students.get(0);
            Student low = students.get(0);

            for (Student s : students) {
                sum += s.grade;
                if (s.grade > top.grade) top = s;
                if (s.grade < low.grade) low = s;
            }

            System.out.println("\n--- Summary ---");
            System.out.printf("Average: %.2f%n", (sum / students.size()));
            System.out.println("High: " + top.name + " (" + top.grade + ")");
            System.out.println("Low: " + low.name + " (" + low.grade + ")");
        }
        scanner.close();
    }
}
