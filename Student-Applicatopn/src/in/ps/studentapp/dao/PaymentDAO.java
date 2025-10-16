package in.ps.studentapp.dao;

import java.util.ArrayList;

import in.ps.studentapp.dto.Payment;

public interface PaymentDAO {
	public boolean insertPayment(Payment p);
	public boolean UpdatePayment(Payment p);
	public boolean deletePayment(Payment p);
	public Payment getPayment(int paymentId);
	public ArrayList<Payment> getPaymentByStudentId(int StudentId);
	public ArrayList<Payment> getPayment();
}
