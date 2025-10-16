package in.ps.studentapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import in.ps.studentapp.connection.Connector;
import in.ps.studentapp.dto.Courses;
import in.ps.studentapp.dto.Student;

public class CourseDAOImpl  implements CourseDAO{
	private Connection con;
	public CourseDAOImpl() {
		this.con=Connector.requestConnection();
	}

	@Override
	public boolean insertCourse(Courses c) {
		
		String query="INSERT INTO Courses VALUES(0,?,?,?,?)";
		int i=0;
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1,c.getCourseName());
			ps.setString(2,c.getCourseInfo());
			ps.setInt(3,c.getMonth());
			ps.setDouble(4,c.getFees());
			 i =ps.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(i>0) {
			return true;
		}else {
			return false;
		}
	}

	@Override
	public boolean updateCourse(Courses c) {
		String query="UPDATE courses set CourseName=?,CourseInfo=?,Month=?,Fee=? where CourseId=?";
		int i=0;
		try {
			PreparedStatement ps= con.prepareStatement(query);
			ps.setString(1,c.getCourseName());
			ps.setString(2,c.getCourseInfo());
			ps.setInt(3,c.getMonth());
			ps.setDouble(4,c.getFees());
			ps.setInt(5, c.getCourseId());
			i=ps.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		if(i>0) {
			return true;
		}else {
			return false;
		}
	}

	@Override
	public boolean deleteCourse(int CourseId) {
		int i=0;
		String query="delete from courses where CourseId=?";
		try {
			PreparedStatement ps= con.prepareStatement(query);
			ps.setInt(1,CourseId);
			i=ps.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		if(i>0) {
			return true; 
		}else {
			return false; 
		}
		
	}


	

	@Override
	public ArrayList<Courses> getCourses() {
		ArrayList<Courses> courses=new ArrayList<Courses>();
		Courses c=null;
		String query="select * from courses";
		try {
			PreparedStatement ps= con.prepareStatement(query);
			ResultSet rs= ps.executeQuery();
			while(rs.next()) {
				c=new Courses();
				c.setCourseId(rs.getInt("CourseID"));
				c.setCourseName(rs.getString("CourseName"));
				c.setCourseInfo(rs.getString("CourseInfo"));
				c.setMonth(rs.getInt("Month"));
				c.setFees(rs.getDouble("Fees"));
				courses.add(c);
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		
	
		return courses;
	}

	@Override
	public Courses getCourse(int CourseID) {
		
		Courses c=null;
		String query="Select * from courses where CourseId=?";
		try {
			PreparedStatement ps= con.prepareStatement(query);
			ps.setLong(1,CourseID);
			ResultSet rs= ps.executeQuery();
			
			while(rs.next()) {
				c=new Courses();
				c.setCourseId(rs.getInt("CourseID"));
				c.setCourseName(rs.getString("CourseName"));
				c.setCourseInfo(rs.getString("CourseInfo"));
				c.setMonth(rs.getInt("Month"));
				c.setFees(rs.getDouble("Fee"));
				
			}
			
			
		} catch (SQLException e) {
			// TODO: handle exception
		}
		
		
		return c;
	}

	}


