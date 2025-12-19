import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class StudentFunctionsHashMap {
	private Map<String, Student> st = new HashMap<String, Student>();
	private List<String> key = new ArrayList<String>(); 
	private Scanner scanner = new Scanner(System.in);
	
	//등록 기능
	public void enrollStudent(){
		String studentID; //학번
		boolean existID = false;
		
		while(true) {
			System.out.print("학번(9자리): ");
			studentID = scanner.nextLine();
			if(studentID.length() != 9) {
				System.out.println("9자리를 입력해주세요.\n");
				continue;
			}
			
			for(String sID : st.keySet()){
				if(sID.equals(studentID)) {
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
		
		st.put(studentID, new Student());
		
		for(String sID : st.keySet()) {
			if(sID.equals(studentID)) {
				
				key.add(sID);
				st.get(sID).setStudentID(studentID);
				
				System.out.print("이름: ");
				st.get(sID).setName(scanner.nextLine());
				System.out.print("전공: ");
				st.get(sID).setMajor(scanner.nextLine());
				
				
				
				System.out.print("연락처(xxx-xxxx-xxxx): ");
				st.get(sID).setTelNumber(scanner.nextLine());
				System.out.print("학년(1~4): ");
				st.get(sID).setGrade(scanner.nextInt());
				scanner.nextLine();
				
				
				while(true) {
					boolean sex = true;
					
					System.out.print("성별(남/여): ");
					String sexValue = scanner.nextLine();
					
					if(sexValue.equals("남")) sex = true;
					else if(sexValue.equals("여")) sex = false;
					else {
						System.out.println("다시");
						continue;
					}
					st.get(sID).setSex(sex);
					break;
				}
					
				System.out.println("등록완료!!!!!");
				break;
			}
		}
	}
	
//---------------------------------------------------------------------------------------------------------------
//---------------------------------------------------------------------------------------------------------------
	
	//조회 기능(전체)
	public void searchList() {
		if(st.isEmpty()) System.out.println("등록된 학생이 없습니다.");
		else {
			System.out.println("\n학번\t\t이름");
			Collections.sort(key);
			for(int i = 0; i < key.size(); i++) {
				System.out.println(st.get(key.get(i)).getStudentID() + "\t" + st.get(key.get(i)).getName());
			}
		}
	}
	
//---------------------------------------------------------------------------------------------------------------
//---------------------------------------------------------------------------------------------------------------
	
	
	//조회 기능(특정)
	public void searchEach() {
		boolean find = false;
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
	    
	    for(String sID : st.keySet()){
			if(sID.equals(studentID)) {
				String sex;
	    		
	    		if(st.get(sID).isSex()) sex = "남";
	    		else sex = "여";
	    		
	    		System.out.println();	
	    		System.out.println("학번: " + st.get(sID).getStudentID());
	    		System.out.println("이름: " + st.get(sID).getName());
	    		System.out.println("전공: " + st.get(sID).getMajor());
	    		System.out.println("연락처: " + st.get(sID).getTelNumber());
	    		System.out.println("학년: " + st.get(sID).getGrade());
	    		System.out.println("성별: " + sex);
	    		
	    		find = true;
	    		break; 		
			}
        }
	    if(!find) System.out.println("\n존재하지 않는 학생입니다.");
	}
	
//---------------------------------------------------------------------------------------------------------------
//---------------------------------------------------------------------------------------------------------------
		
	//삭제기능
	public void deleteStudent(){
		boolean find = false;
		String studentID;
		char delCheck;
		
		while(true) {
			System.out.print("삭제하실 학생의 학번 입력(9자리): ");
			studentID = scanner.nextLine();
			if(studentID.length() != 9) {
				System.out.println("9자리를 입력해주세요.\n");
				continue;
			}
			
			for(String sID : st.keySet()){
				if(sID.equals(studentID)) {
					find = true;
					break;
				}
            }
			
			if(!find) {
				System.out.println("존재하지 않는 학생입니다.다시 입력해주세요.\n");
				continue;
			}
			break;
		}
		
		System.out.print("정말로 삭제하시겠습니까?(y/n)");
		delCheck = scanner.nextLine().charAt(0);
		
		if(delCheck == 'y') {
			st.remove(studentID);
			System.out.println("삭제완료!!!!!");
		} else System.out.println("삭제를 취소합니다.");
	}
	
//---------------------------------------------------------------------------------------------------------------
//---------------------------------------------------------------------------------------------------------------
	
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

		for(String sID : st.keySet()) {
			if(sID.equals(studentID)) {
				System.out.print("새 이름: ");
				st.get(sID).setName(scanner.nextLine());
				System.out.print("새 연락처(xxx-xxxx-xxxx): ");
				st.get(sID).setTelNumber(scanner.nextLine());
				System.out.print("새 전공: ");
				st.get(sID).setMajor(scanner.nextLine());
				System.out.print("새 학년(1~4): ");
				st.get(sID).setGrade(scanner.nextInt());
				scanner.nextLine();
				
				System.out.println("수정완료!!!!!");
				
				find = true;
			}
		}
		
		if(!find) System.out.println("\n존재하지 않는 학생입니다.");
	}
}