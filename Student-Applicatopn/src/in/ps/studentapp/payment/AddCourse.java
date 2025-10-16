package in.ps.studentapp.payment;

import java.util.Scanner;

import in.ps.studentapp.dao.CourseDAO;
import in.ps.studentapp.dao.PaymentDAO;
import in.ps.studentapp.dao.PaymentDAOImpl;
import in.ps.studentapp.dto.CourseInfo;
import in.ps.studentapp.dto.Courses;
import in.ps.studentapp.dto.Payment;
import in.ps.studentapp.dto.Student;

public class AddCourse {
		public static void addCourse(Student s) {
			Scanner sc = new Scanner(System.in);
			PaymentDAO pdao= new PaymentDAOImpl();
			Courses c=CourseInfo.courseInfo();
			boolean res=false;
			if(c!=null) {
				System.out.println("Bill Amount is Rs."+c.getFees()+"/-");
				Payment p =new Payment();
				  p.setStudentId(s.getId());
	                p.setCourseId(c.getCourseId());
	                p.setMethod(p.getMethod());
	                p.setTransactionId(Transaction.generateTransaction());
	               
	               
	               
	                
	                	  int choice=0;
	  	                System.out.println("Enter the Payment Mode");
	  	                System.out.println("1. Cash");
	  	                System.out.println("2. UPI");
	  	                System.out.println("3. Credit Card");
	  	                System.out.println("4. Debit Card");
	  	                
	  	                int payment=0;
	  	                payment =sc.nextInt();
	  	                switch(payment) {
	  	                case 1:p.setMethod("Cash");
	  	                	break;
	  	                case 2:p.setMethod("UPI");
	  	                	break;
	  	                case 3:p.setMethod("Credit Card");
	  	                	break;
	  	                case 4:p.setMethod("Debit Card");
	  	                	break;
	  	                
	  	                	default:System.out.println("Invalid option");
	  	                }
	  	             
	  	              p.setPath("NA");
	  	              
	  	               res=pdao.insertPayment(p);
	  	               
	  	               if(res) {
	  	            	   System.out.println("Course added Successfully");
	  	               }else {
	  	            	   System.out.println("Failed to add Course");
	  	               }
	              
			}
			
		}
}
