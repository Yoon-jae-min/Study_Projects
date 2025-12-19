import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;

public class StudentFunctionArrayList {
	private List<Student> st = new ArrayList<Student>();
	private Scanner scanner = new Scanner(System.in);
	
	//등록 기능
	public void enrollStudent(){
		String studentID;
		boolean existID = false;
		char check;
		
		while(true) {
			studentID = sIDCheck("학번을 입력하세요");
			
			if(studentID.equals("취소")) return;
			
			for(int i = 0; i < st.size(); i++){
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
			
			System.out.print("입력하신 학번이 " + studentID + " 맞습니까?(y/n): ");
			check = scanner.nextLine().charAt(0);
			
			if(check == 'y') {}
			else {
				System.out.println();
				continue;
			}
				
			break;
		}	
		
		st.add(new Student());
		st.get(st.size() - 1).setStudentID(studentID);
		
		nameMajorCheckInput("이름을 입력하세요");
		nameMajorCheckInput("전공을 입력하세요");
		telCheckInput("연락처를 입력하세요");
		gradeCheckInput("학년");
		
		while(true) {
			boolean sex = true;
			
			System.out.print("성별(남/여): ");
			String sexValue = scanner.nextLine();
			
			if(sexValue.equals("남")) sex = true;
			else if(sexValue.equals("여")) sex = false;
			else {
				System.out.println("'남/여'로 입력하세요.");
				continue;
			}
			st.get(st.size() - 1).setSex(sex);
			break;
		}
		System.out.println("등록완료!!!!!");
	}
	
//---------------------------------------------------------------------------------------------------------------
	
	//조회 기능(전체)
	public void searchList() {
		System.out.print("\n=============현재 등록 학생===============");
		System.out.println("\n학번\t\t이름");
		if(st.isEmpty()) System.out.println("등록된 학생이 없습니다.");
		else {
			for(int i = 0; i < st.size(); i++) {
				System.out.println(st.get(i).getStudentID() + "\t" + st.get(i).getName());
			}
		}
		System.out.println();
	}
	
//---------------------------------------------------------------------------------------------------------------
		
	//조회 기능(특정)
	public void searchEach() {
		boolean find = false;
		String studentID;
		
		if(st.isEmpty()) {}
		else {
			while(true) {
				studentID = sIDCheck("조회하고자하는 학생의 학번 입력");
				
				if(studentID.equals("취소")) return;
			    
			    for(int i = 0; i < st.size(); i++){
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
			    if(!find) System.out.println("\n해당 학번의 학생을 찾을 수 없습니다.");
			    else break;
			}
			
		}
	}
	
//---------------------------------------------------------------------------------------------------------------
		
	//삭제기능
	public void deleteStudent(){
		boolean find = false;
		String studentID;
		char delCheck;
		
		if(st.isEmpty()) {}
		else {
			while(true) {
				
				studentID = sIDCheck("삭제하실 학생의 학번 입력");
				
				if(studentID.equals("취소")) return;
				
				for(int i = 0; i < st.size(); i++){
					if(st.get(i).getStudentID().equals(studentID)) {
						find = true;
						
						System.out.print("정말로 삭제하시겠습니까?(y/n)");
						delCheck = scanner.nextLine().charAt(0);
						
						if(delCheck == 'y') {
							st.remove(i);
							System.out.println("삭제완료!!!!!");
						} else System.out.println("삭제를 취소합니다.");
							
						break;
					}
	            }
				
				if(!find) System.out.println("\n해당 학번의 학생을 찾을 수 없습니다.");
				else break;
			}
		}
	}
	
//---------------------------------------------------------------------------------------------------------------
	
	//수정기능
	public void editStudent() {
		boolean find = false;
		String studentID;
		
		if(st.isEmpty()) {}
		else {
			while(true) {
				studentID = sIDCheck("변경하고자하는 학생의 학번 입력");
				
				if(studentID.equals("취소")) return;

				for(int i = 0; i < st.size(); i++) {
					if(st.get(i).getStudentID().equals(studentID)) {

						//새 이름, 새 전공, 새 연락처 수정
						nameMajorCheckInput("새 이름을 입력하세요(건너뛰려면 엔터)");
						nameMajorCheckInput("새 전공을 입력하세요(건너뛰려면 엔터)");
						telCheckInput("새 연락처를 입력하세요(건너뛰려면 엔터)");
						gradeCheckInput("새 학년을 입력하세요(건너뛰려면 엔터)");
						
						System.out.println("학생 정보가 수정되었습니다.");
						
						find = true;
					}
				}
				
				if(!find) System.out.println("\n해당 학번의 학생을 찾을 수 없습니다.");
				else break;
			}
			
		}
	}
	
//------------------------------------------------------------------------------------------------------------------------------------------------------
	
	private String sIDCheck(String message) {
		String studentID;
		while(true) {
			System.out.print(message + "(9자리, 취소하려면 '취소'입력): ");
			studentID = scanner.nextLine();
			
			if(studentID.equals("취소")) {
				System.out.println("메뉴로 돌아갑니다.......");
				break;
			}
			if(studentID.length() != 9) {
				System.out.println("9자리를 입력해주세요.\n");
				continue;
			}
			
			break;
		}
		
		return studentID;
	}
	
	private void telCheckInput(String message) {
		String telNumber;
		while(true) {
			System.out.print(message + "(연속된 숫자로 입력): 010-");
			telNumber = scanner.nextLine();
			
			if(telNumber.isEmpty()) break;
			
			if(telNumber.length() != 8) {
				System.out.println("8자리를 입력해주세요!!!!");
				continue;
			}
			telNumber = "010-" + telNumber.substring(0, 4) + "-" + telNumber.substring(4);
			st.get(st.size() - 1).setTelNumber(telNumber);
			break;
		}
	}
	
	private void nameMajorCheckInput(String message) {
		String value;
		while(true) {
			System.out.print(message + ": ");
			value = scanner.nextLine();
			
			if(value.isEmpty()) break;
			
			if(!Pattern.matches("[a-zA-Z가-힣ㄱ-ㅎ]+", value)) {
				System.out.println("문자만 입력해주세요!!\n");
				continue;
			}
			
			if(message.equals("이름을 입력하세요") || message.equals("새 이름을 입력하세요")) st.get(st.size() - 1).setName(value);
			else st.get(st.size() - 1).setMajor(value);
			
			break;
		}	
    }
	
	private void gradeCheckInput(String message) {
		String temp;
		int grade;
		
		while(true) {
			System.out.print(message + "(1~4): ");
			temp = scanner.nextLine();
			
			if(temp.isEmpty()) break;
			
			grade = Character.getNumericValue(temp.charAt(0));
			
			if(grade == 0) break;
			
			if(grade >= 1 && grade <= 4) {
				st.get(st.size() - 1).setGrade(grade);
				break;
			}
			else System.out.println("1~4까지의 숫자만 입력해주세요!!!");
		}
	}
}
