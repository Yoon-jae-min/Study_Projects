import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class StudentDB {
	private String studentID; //학번
	private String name;  //이름
	private String major;  //전공
	private String telNumber;  //전화번호
	private String sex;  //성별 True = 남, False = 여
	private int grade = 1;  //학년
	
	public String getStudentID() {
		return studentID;
	}
	
	public void setStudentID(String studentID) {
		this.studentID = studentID;
	}
	
	public String getSex() {
		return sex;
	}
	
	public void setSex(String sex) {
		this.sex = sex;
	}

	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getMajor() {
		return major;
	}
	
	public void setMajor(String major) {
		this.major = major;
	}
	
	public int getGrade() {
		return grade;
	}
	
	public void setGrade(int grade) {
		this.grade = grade;
	}
	
	public String getTelNumber() {
		return telNumber;
	}
	
	public void setTelNumber(String telNumber) {
		this.telNumber = telNumber;
	}	

//	public void connectionDB(String choiceDML) {
//		Connection conn = null;
//		try {
//			Class.forName("oracle.jdbc.OracleDriver");
//			
//			conn = DriverManager.getConnection(
//					"jdbc:oracle:thin:@localhost:1521/xe",
//					"scott",
//					"tiger"
//					);
//			
//			if(choiceDML.equals("enroll")) {
//				
//			}
//			else if(choiceDML.equals("searchAll")) {
//				
//			}
//			else if(choiceDML.equals("search")) {
//				
//			}
//			else if(choiceDML.equals("edit")) {
//				
//			}
//			else if(choiceDML.equals("delete")) {
//				
//			}
//			
//		} catch (ClassNotFoundException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} finally {
//			if(conn != null) {
//				try {
//					//연결 끊기
//					conn.close();
//					System.out.println("연결 끊기");
//				} catch (SQLException e) {}
//			}
//		}
//	}
}