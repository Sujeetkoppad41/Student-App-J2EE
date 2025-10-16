package in.ps.studentapp.dto;

import java.util.ArrayList;
import java.util.Scanner;

import in.ps.studentapp.dao.CourseDAO;
import in.ps.studentapp.dao.CourseDAOImpl;

public class CourseInfo {
	
	 static CourseDAO cdao= new CourseDAOImpl();
	 static Scanner sc= new Scanner(System.in);
	 
	 public static Courses courseInfo() {
		 ArrayList<Courses> courses =cdao.getCourses();
		 for(Courses c:courses) {
			 System.out.println(c);
		 }
		 System.out.println("Enter the Course_Id for further step");
		 Courses c=cdao.getCourse(sc.nextInt());
		 return c;
	 }

	public static void update() {
		Courses c=courseInfo();
		if(c==null) {
			System.out.println(" not found!");
	        return;
		}
		int choice=0;
		do {
			System.out.println("Enter the feild to be updated:");
			System.out.println("1. CouseName:");
			System.out.println("2. CourseInfo:");
			System.out.println("3. Duration(in month)");
			System.out.println("4. Fees");
			System.out.println("5. Exit");
			
			choice=sc.nextInt();
			switch(choice) {
			case 1:
				System.out.println("Enter the CourseName:");
				sc.nextLine();
				c.setCourseName(sc.nextLine());
				break;
			case 2:
				System.out.println("Enter the CourseInfo:");
				sc.nextLine();
				c.setCourseInfo(sc.nextLine());
				break;
			case 3:
				System.out.println("Enter the duration(in month)");
				c.setMonth(sc.nextInt());
				break;
			case 4:
				System.out.println("Enter the Fees");
				c.setFees(sc.nextDouble());
				break;
			case 5:
				System.out.println("back to main");
				break;
				default:
					System.out.println("invalid");
			}
			boolean result1=cdao.updateCourse(c);
			if(result1) {
				System.out.println("course Added successfully");
			}else {
				System.out.println("failed to Added the course");
			}
		}while(choice!=5);
				
	}

	public static void delete() {
		Courses c= courseInfo();

		boolean result=cdao.deleteCourse(c.getCourseId());
		if(result) {
			System.out.println("Course deleted");
		}
		else {
			System.out.println("Failed to delete course");
		}
	}

}
