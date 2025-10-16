package in.ps.studentapp.test;

import java.util.ArrayList;
import java.util.Scanner;

import com.mysql.cj.x.protobuf.MysqlxCrud.Update;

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
import in.ps.studentapp.payment.AddCourse;

public class App {
	

	public static void options(Student s) {
		StudentDAO sdao= new StudentDAOImpl();
		CourseDAO cdao= new CourseDAOImpl();
		PaymentDAO pdao= new PaymentDAOImpl();
		
		Scanner sc = new Scanner(System.in);
		int choice=0;
		
		do {
			ArrayList<Payment> payments= pdao.getPaymentByStudentId(s.getId());
			System.out.println(s.getName());
			
			System.out.println("1. VIEW PURCHASED COURSE");
			System.out.println("2. ADD COURSE");
			System.out.println("3. VIEW ACCOUNT");
			System.out.println("4.UPDATE ACCOUNT");
			System.out.println("5. VIEW PAYMENT AND STATUS");
			System.out.println("6. EXIT");
			choice = sc.nextInt();
			switch(choice) {
			
			case 1:
				if(payments==null||payments.isEmpty()) {
					System.out.println("NO course Found");
			}else {
				for(Payment p:payments) {
					Courses c=cdao.getCourse(p.getCourseId());
					if(p.getStatus().equalsIgnoreCase("Pending")) {
						System.out.println("Cours Name : "+c.getCourseName());
						System.out.println("Status : "+p.getStatus());
						System.out.println("Course will be purchased once admin approves");
						}
						else {
					System.out.println(c);
					}
					
				}
			}
			break;
			 
			case 2:
				AddCourse.addCourse(s);
				

				break;
				
			case 3:
			System.out.println(s);
            break;
            
			case 4:UpdateAccount.updateAccount(s);
				break;
				
			case 5:for(Payment p:payments) {
				System.out.println(p);
			}
			}
		} while (choice != 6);
		
	}
}
