package in.ps.studentapp.dto;

public class Payment {
	private int paymentID;
	private int studentId;
	private	int courseId;
	private	long transactionId;
	private	String method;
	private	String status;
	private String path;
	private	String date;
	public int getPaymentID() {
		return paymentID;
	}  
	public void setPaymentID(int paymentID) {
		this.paymentID = paymentID;
	}
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public int getCourseId() {
		return courseId;
	}
	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}
	public long getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(long transactionId) {
		this.transactionId = transactionId;
	}
	public String getMethod() {
		return method;
	}
	public void setMethod(String method) {
		this.method = method;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getPath() {
		return path;
	}
	public void setPath(String path) {
		this.path = path;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	@Override
	public String toString() {
		return "Payment [paymentID=" + paymentID + ", studentId=" + studentId + ", courseId=" + courseId
				+ ", transactionId=" + transactionId + ", method=" + method + ", status=" + status + ", path=" + path
				+ ", date=" + date + "]";
	}
	
	
	
		
}
