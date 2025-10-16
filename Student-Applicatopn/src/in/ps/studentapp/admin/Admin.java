package in.ps.studentapp.admin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.Scanner;

import in.ps.studentapp.connection.Connector;
import in.ps.studentapp.dao.CourseDAO;
import in.ps.studentapp.dao.CourseDAOImpl;
import in.ps.studentapp.dao.PaymentDAO;
import in.ps.studentapp.dao.PaymentDAOImpl;
import in.ps.studentapp.dao.StudentDAO;
import in.ps.studentapp.dao.StudentDAOImpl;
import in.ps.studentapp.dto.CourseInfo;
import in.ps.studentapp.dto.Courses;
import in.ps.studentapp.dto.Payment;
import in.ps.studentapp.dto.Student;

public class Admin {
	private Connection con;
	public Admin() {
		this.con=Connector.requestConnection();
	}
	public static void  admin(Student s) {
		StudentDAO sdao= new StudentDAOImpl();
		CourseDAO cdao= new CourseDAOImpl();
		PaymentDAO pdao=new PaymentDAOImpl();
			
		
	Scanner sc = new Scanner(System.in);
	
	int choice=0;
	Courses c =null;
	
	do {
		System.out.println("1. View All users");
		System.out.println("2. Delete User");
		System.out.println("3. Add Course");
		System.out.println("4. Update Course");
		System.out.println("5. Delete Course");
		System.out.println("6. View Payment");
		System.out.println("7. Approve Payment");
		System.out.println("8. Exit");
		choice=sc.nextInt();
		
		switch(choice) {
		case 1:	ArrayList<Student>students=sdao.getStudent();
				if(students.isEmpty()) {
					System.out.println("No Student is Found");
				}else{
					for(Student st:students) {
						System.out.println(st);
					}
				}
			break;
			
		case 2:System.out.println("Enter the Student_Id to delete");
				int id=sc.nextInt();
				boolean result1=sdao.deleteStudent(id);
				if(result1) {
					System.out.println("Data deleted Successfully");
				}else {
					System.out.println("Data Delete Failed");
				}
			break;
			
			
		case 3: c=new Courses();
		System.out.println("Enter the CourseName:");
		sc.nextLine();
		c.setCourseName(sc.nextLine());
		System.out.println("Enter the CourseInfo:");
		c.setCourseInfo(sc.nextLine());
		System.out.println("Enter the duration(in Month):");
		c.setMonth(sc.nextInt());
		System.out.println("Enter the Course Fee:");
		c.setFees(sc.nextDouble());
		boolean result12= cdao.insertCourse(c);
		if(result12) {
			System.out.println("Course Added");
		}
		else {
			System.out.println("Failed to Added");
		}
		
			break;
		case 4:CourseInfo.update();
			break;
		case 5:CourseInfo.delete();
			break;
		case 6:ArrayList<Payment> payments=pdao.getPayment();
				for(Payment p:payments) {
					System.out.println(payments);
				}
			break;
		case 7:ArrayList<Payment> payment=pdao.getPayment();
		for(Payment p:payment) {
			System.out.println(p);
		}
		System.out.println("Enter the payment Id to be updated:");
				Payment p=pdao.getPayment(sc.nextInt());
				System.out.println("1. Approve");
				System.out.println("2. Decline");
				int i=sc.nextInt();
				if(i==1) {
				p.setStatus("Successful");
				}
				else if(i==2) {
				p.setStatus("Failed");
				}
				else {
				System.out.println("Invalid response");
				}
				boolean results=pdao.UpdatePayment(p);
				if(results) {
					System.out.println("Payment status updated!");
					}
					else {
					System.out.println("Failed to update the payment status");
					}
			break;
		case 8:System.out.println("Going back main menu");
			break;
			default:System.out.println("Invalid Option ,Try Again");
		
		}
		
	} while (choice!=8);
	
	
	}
}

	
	
	