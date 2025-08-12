package main;

import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Age: ");
                int age = sc.nextInt();
                sc.nextLine();
                System.out.print("Grade: ");
                String grade = sc.nextLine();
                dao.addStudent(new Student(name, age, grade));
                System.out.println("✅ Student Added!");
            }
            else if (choice == 2) {
                dao.viewStudents();
            }
            else if (choice == 3) {
                System.out.print("Enter ID to update: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("New Name: ");
                String name = sc.nextLine();
                System.out.print("New Age: ");
                int age = sc.nextInt();
                sc.nextLine();
                System.out.print("New Grade: ");
                String grade = sc.nextLine();
                dao.updateStudent(new Student(id, name, age, grade));
                System.out.println("✅ Student Updated!");
            }
            else if (choice == 4) {
                System.out.print("Enter ID to delete: ");
                int id = sc.nextInt();
                dao.deleteStudent(id);
                System.out.println("✅ Student Deleted!");
            }
            else if (choice == 5) {
                System.out.println("Exiting...");
                break;
            }
            else {
                System.out.println("❌ Invalid Option!");
            }
        }
        sc.close();
    }
}

