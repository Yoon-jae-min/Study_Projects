import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentConnectDB {
	StudentFunctionsHashMapDB testDB;
	
	public void insertDB(String studenID) {
		Connection conn = null;
		try {
			//JDBC Driver 등록
			Class.forName("oracle.jdbc.OracleDriver");
			
			//연결하기
			conn = DriverManager.getConnection(
				"jdbc:oracle:thin:@localhost:1521/xe", 
				"scott", 
				"tiger"
			);	
			
			//매개변수화된 SQL 문 작성
			String sql = new StringBuilder()
					.append("Insert into ")
					.append("values(?, ?, ?, ?, ?, ?)")
					.toString();
			
			//PreparedStatement 얻기 및 값 지정
			PreparedStatement pstmt = conn.prepareStatement(sql);
//			pstmt.setString(1, studenID);
//			pstmt.setString(2, testDB.nameMajorCheck(studenID, sql));
//			pstmt.setString(3, testDB.nameMajorCheck(studenID, sql));
//			pstmt.setString(4, testDB.telCheck(studenID, sql));
//			pstmt.setInt(5, 3);  //boards 테이블에 있는 게시물 번호(bno) 지정
			
			//SQL 문 실행
			int rows = pstmt.executeUpdate();
			System.out.println("수정된 행 수: " + rows);
			
			//PreparedStatement 닫기
			pstmt.close();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if(conn != null) {
				try { 
					//연결 끊기
					conn.close(); 
				} catch (SQLException e) {}
			}
		}
	}
}
