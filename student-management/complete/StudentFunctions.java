import java.util.ArrayList;
import java.util.Scanner;

public class StudentFunctions {
	private ArrayList<Student> st = new ArrayList<Student>();
	private Scanner scanner = new Scanner(System.in);
	
	//등록 기능
	public void enrollStudent(){
		String studentID; //학번
		String name;  //이름
		String major;  //전공
		String telNumber;  //전화번호
		String sexValue; //성별 scanner
		int grade;  //학년
		boolean sex = true;  //성별
		boolean existID = false;
		
		while(true) {
			System.out.print("학번(9자리): ");
			studentID = scanner.nextLine();
			if(studentID.length() != 9) {
				System.out.println("9자리를 입력해주세요.\n");
				continue;
			}
			
			for(int i = 0; i < st.size(); i++) {
				if(st.get(i).getStudentID().equals(studentID)) {
					System.out.println("이미 존재하는 학번 입니다. 다시 입력해주세요.\n");
					existID = true;
					break;
				}
			}
			if(existID) {
				existID = false;
				continue;
			}
			
			break;
		}
		
		System.out.print("이름: ");
		name = scanner.nextLine();
		System.out.print("전공: ");
		major = scanner.nextLine();
		System.out.print("연락처(xxx-xxxx-xxxx): ");
		telNumber = scanner.nextLine();
		System.out.print("학년(1~4): ");
		grade = scanner.nextInt();
		scanner.nextLine();
		System.out.print("성별(남/여): ");
		sexValue = scanner.nextLine();
		
		
		if(sexValue.equals("남")) sex = true;
		else if(sexValue.equals("여")) sex = false;
		
		st.add(new Student(name, major, telNumber, studentID, sex, grade));
		
		System.out.println("등록완료!!!!!");
	}
	
	//조회 기능(전체)
	public void searchList() {
		System.out.println("\n학번\t\t이름");
		for(int i = 0; i < st.size(); i++) {
			System.out.println(st.get(i).getStudentID() + "\t" + st.get(i).getName());
		}
	}
	
	
	//조회 기능(특정)
	public void searchEach() {
		boolean existID = false;
		String studentID;
		
		while(true) {
			System.out.print("조회하고자하는 학생의 학번 입력(9자리): ");
			studentID = scanner.nextLine();
			
			if(studentID.length() != 9) {
				System.out.println("9자리를 입력해주세요.\n");
				continue;
			}
			
			break;
		}
		
		
	    boolean find = false;
	    
	    for(int i = 0; i < st.size(); i++) {
	    	if(st.get(i).getStudentID().equals(studentID)) {
	    		String sex;
	    		
	    		if(st.get(i).isSex()) sex = "남";
	    		else sex = "여";
	    		
	    		System.out.println();	
	    		System.out.println("학번: " + st.get(i).getStudentID());
	    		System.out.println("이름: " + st.get(i).getName());
	    		System.out.println("전공: " + st.get(i).getMajor());
	    		System.out.println("연락처: " + st.get(i).getTelNumber());
	    		System.out.println("학년: " + st.get(i).getGrade());
	    		System.out.println("성별: " + sex);
	    		
	    		find = true;
	    		break; 		
	    	}
	    }
	    
	    if(!find) System.out.println("\n존재하지 않는 학생입니다.");
	}
	
	
	//삭제기능
	public void deleteStudent(){
		boolean existID = false;
		String studentID;
		char delCheck;
		
		while(true) {
			System.out.print("삭제하실 학생의 학번 입력(9자리): ");
			studentID = scanner.nextLine();
			if(studentID.length() != 9) {
				System.out.println("9자리를 입력해주세요.\n");
				continue;
			}
			
			for(int i = 0; i < st.size(); i++) {
				if(st.get(i).getStudentID().equals(studentID)) {
					existID = true;
					break;
				}
			}
			
			if(!existID) {
				System.out.println("존재하지 않는 학생입니다.다시 입력해주세요.\n");
				continue;
			}
			break;
		}
		
		System.out.print("정말로 삭제하시겠습니까?(y/n)");
		delCheck = scanner.nextLine().charAt(0);
		
		if(delCheck == 'y') {
			for(int i = 0; i < st.size(); i++) {
				if(st.get(i).getStudentID().equals(studentID)) {
					st.remove(i);
					System.out.println("삭제완료!!!!!");
					break;
				}
			}
		} else System.out.println("삭제를 취소합니다.");
		
	}
	
	
	//수정기능
	public void editStudent() {
		boolean find = false;
		String studentID;
		
		while(true) {
			System.out.print("변경하고자하는 학생의 학번 입력(9자리): ");
			studentID = scanner.nextLine();
			if(studentID.length() != 9) {
				System.out.println("9자리를 입력해주세요.\n");
				continue;
			}
			break;
		}

		for(int i = 0; i < st.size(); i++) {
			if(st.get(i).getStudentID().equals(studentID)) {
				System.out.print("새 이름: ");
				st.get(i).setName(scanner.nextLine());
				System.out.print("새 연락처(xxx-xxxx-xxxx): ");
				st.get(i).setTelNumber(scanner.nextLine());
				System.out.print("새 전공: ");
				st.get(i).setMajor(scanner.nextLine());
				System.out.print("새 학년(1~4): ");
				st.get(i).setGrade(scanner.nextInt());
				scanner.nextLine();
				
				System.out.println("수정완료!!!!!");
				
				find = true;
			}
		}
		
		if(!find) System.out.println("\n존재하지 않는 학생입니다.");
	}
}