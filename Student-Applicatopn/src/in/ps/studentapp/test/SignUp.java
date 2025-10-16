package in.ps.studentapp.test;

import java.util.Scanner;

import in.ps.studentapp.dao.StudentDAO;
import in.ps.studentapp.dao.StudentDAOImpl;
import in.ps.studentapp.dto.Student;

public class SignUp {
	
	public static void signUp() {
		Scanner sc= new Scanner(System.in);
		Student s= new Student();
		System.out.println("Enter the Name");
		s.setName(sc.next());
		System.out.println("Enter the Phone Number");
		s.setPhone(sc.nextLong());
		System.out.println("Enter the Mail");
		s.setMail(sc.next());
		System.out.println("Enter the password");
		String password=sc.next();
		System.out.println("Confirm the password");
		String confirmPassword=sc.next();
		if(password.equals(confirmPassword)) {
			s.setPassword(confirmPassword);
			StudentDAO sado=new StudentDAOImpl();
			boolean result=sado.insertStudent(s);
			if(result) {
				System.out.println("Data Saved Successfully");
			}else {
				System.out.println("Failed to save Data");
			}
			
		}else {
			System.out.println("Password Mismatch");
		}
		
	}

}
