package in.ps.studentapp.test;

import java.util.Scanner;

import in.ps.studentapp.admin.Admin;
import in.ps.studentapp.dao.StudentDAO;
import in.ps.studentapp.dao.StudentDAOImpl;
import in.ps.studentapp.dto.Student;

public class LogIn {
	public static void logIn() {
		System.out.println("====Login Page====");
		StudentDAO sado= new StudentDAOImpl();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the mail");
		String mail=sc.next();
		System.out.println("Enter the password");
		String password=sc.next();
		Student s= sado.getStudent(mail, password);
		if(s!=null) {
			System.out.println("Login Successful");
			if(s.getId()==1) {
				System.out.println("Access to Admin");
				Admin.admin(s);
			}else {
				App.options(s);//normal user
			}
			
		}else {
			System.out.println("Login Failed");
		}
	}
	

}
