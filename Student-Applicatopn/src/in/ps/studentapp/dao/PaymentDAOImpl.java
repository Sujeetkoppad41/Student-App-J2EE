package in.ps.studentapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import in.ps.studentapp.connection.Connector;
import in.ps.studentapp.dto.Payment;

public class PaymentDAOImpl  implements PaymentDAO{
	private Connection con;
	public PaymentDAOImpl() {
		this.con=Connector.requestConnection();
	}
	
	@Override
	public boolean insertPayment(Payment p) {
		int i=0;
		String query="INSERT INTO PAYMENT VALUES(0,?,?,?,?,'Pending',?,SYSDATE())";
		try {
			PreparedStatement ps=con.prepareStatement(query);
			
			ps.setInt(1,p.getStudentId());
			ps.setInt(2,p.getCourseId());
			ps.setLong(3,p.getTransactionId());
			ps.setString(4,p.getMethod());
			ps.setString(5,p.getPath());
			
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
	public boolean UpdatePayment(Payment p) {
		
		String query="UPDATE payment set studentId=?,courseId=?,method=?,status=?,path=? where paymentID=? ";
		int i=0;
		try {
			PreparedStatement ps= con.prepareStatement(query);
			ps.setInt(1,p.getStudentId());
			ps.setInt(2,p.getCourseId());
			ps.setString(3, p.getMethod());
			ps.setString(4,p.getStatus());
			ps.setString(5,p.getPath());
			ps.setInt(6, p.getPaymentID());
			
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
	public boolean deletePayment(Payment p) {
		int i=0;
		String query="delete from payment where PaymentId=?";
		try {
			PreparedStatement ps= con.prepareStatement(query);
			ps.setInt(1,p.getPaymentID());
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
	public ArrayList<Payment> getPaymentByStudentId(int StudentId) {
		Payment p=null;
	String query="Select * from payment where studentId=?";
	ArrayList<Payment>payments=new ArrayList<Payment>();
	try {
		PreparedStatement ps =con.prepareStatement(query);
		ps.setInt(1,StudentId);
		ResultSet rs=ps.executeQuery();
		while(rs.next()) {
			p= new Payment();
			p.setPaymentID(rs.getInt("PaymentId"));
			p.setStudentId(rs.getInt("StudentId"));
			p.setTransactionId(rs.getLong("TransactionId"));
			p.setCourseId(rs.getInt("CourseId"));
			p.setMethod(rs.getString("Method"));
			p.setStatus(rs.getString("Status"));
			p.setPath(rs.getString("Path"));
			p.setDate(rs.getString("Date"));
			payments.add(p);
			
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
		return payments;
	}

	@Override
	public ArrayList<Payment> getPayment() {
		ArrayList<Payment> payments = new ArrayList<>();
        String query = "SELECT * FROM PAYMENT";

        try (PreparedStatement ps = con.prepareStatement(query)) {
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Payment p = new Payment();
                p.setPaymentID(rs.getInt("PaymentId"));
                p.setStudentId(rs.getInt("StudentId"));
                p.setCourseId(rs.getInt("CourseId"));
                p.setTransactionId(rs.getLong("TransactionId"));
                p.setMethod(rs.getString("Method"));
    			p.setStatus(rs.getString("Status"));
                p.setPath(rs.getString("Path"));
                p.setDate(rs.getString("Date"));

                payments.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return payments;
    }

	@Override
	public Payment getPayment(int paymentId) {
		Payment p=null;
		String query="SELECT * FROM PAYMENT WHERE PAYMENTID=?";
		try {
		PreparedStatement ps=con.prepareStatement(query);
		ps.setInt(1,paymentId);
		ResultSet rs=ps.executeQuery();
		while(rs.next()) {
		p=new Payment();
		p.setPaymentID(rs.getInt("paymentId"));
		p.setStudentId(rs.getInt("studentId"));
		p.setCourseId(rs.getInt("CourseId"));
		p.setTransactionId(rs.getLong("transactionId"));
		p.setMethod(rs.getString("method"));
		p.setStatus(rs.getString("status"));
		p.setPath(rs.getString("path"));
		p.setDate(rs.getString("date"));
		}
		} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		}
		return p;
		
	}
}


