package in.ps.studentapp.test;

import java.util.Scanner;
import in.ps.studentapp.dao.StudentDAO;
import in.ps.studentapp.dao.StudentDAOImpl;
import in.ps.studentapp.dto.Student;

public class UpdateAccount {

    public static void updateAccount(Student s) {
        Scanner sc = new Scanner(System.in);
        StudentDAO studentDAO = new StudentDAOImpl();
        int choice =0;
        while (choice!=4) {
            System.out.println("\n===== Update Account Menu =====");
            System.out.println("1. Update Name");
            System.out.println("2. Update Phone Number");
            System.out.println("3. Update Email");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter new name: ");
                    
                    s.setName(sc.nextLine());
                    if (studentDAO.updateStudent(s)) {
                        System.out.println("Name updated successfully in DB.");
                    } else {
                        System.out.println("Failed to update name.");
                    }
                    break;

                case 2:
                    System.out.print("Enter new phone number: ");
                    s.setPhone(sc.nextLong());
                    if (studentDAO.updateStudent(s)) {
                        System.out.println("Phone updated successfully.");
                    } else {
                        System.out.println("Failed to update phone.");
                    }
                    break;

                case 3:
                    System.out.print("Enter new email: ");
                    s.setMail(sc.nextLine());
                    if (studentDAO.updateStudent(s)) {
                        System.out.println("Email updated successfully in DB.");
                    } else {
                        System.out.println("Failed to update email.");
                    }
                    break;

                case 4:
                    
                    System.out.println("Exiting Update Menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
