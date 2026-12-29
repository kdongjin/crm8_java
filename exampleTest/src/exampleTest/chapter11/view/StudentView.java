package exampleTest.chapter11.view;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

import exampleTest.chapter11.controller.StudentController;
import exampleTest.chapter11.model.Student;

public class StudentView {
	private StudentController sc;
	private Scanner scan;

	public StudentView() {
		this.sc = new StudentController();
		this.scan = new Scanner(System.in);
	}

	public void StudentMenu() {
		boolean exitFlag = false;
		while (!exitFlag) {
			System.out.printf("\n===== 학생 성적 관리 메뉴 =====\n" + "1. 학생 정보 추가 " + "2. 전체 학생 목록 출력 " + "3. 특정 학생 검색 "
			    + "4. 특정 학생 삭제 " + "5. 특정 학생 정보 수정\n" + "6. 총점 내림차순 정렬 및 석차 부여 " +
					"7. 사용자직접입력 "+ "8. 번호순정렬 " +"9. 프로그램 종료\n");
			System.out.print(">>");
			int no = Integer.parseInt(scan.nextLine());
			switch (no) {
			case 1:
				System.out.println("1.학생정보추가");
				insertStudent();
				break;
			case 2:
				System.out.println("2. 전체 학생 목록 출력");
				printStudent(); 
				break;
			case 3:
				System.out.println("3. 특정 학생 검색");
				searchStudent(); 
				break;
			case 4:
				System.out.println("4. 특정 학생 삭제");
				deleteStudent(); 
				break;
			case 5:
				System.out.println("5. 특정 학생 정보 수정");
				updateStudent(); 
				break;
			case 6:
				System.out.println("6. 총점 내림차순 정렬 및 석차 부여");
				totalRankSortStudent(); 
				break;
			case 7:
				System.out.println("7. 사용자직접입력");
				userInputStudent(); 
				break;
			case 8:
				System.out.println("8. 번호순 정렬");
				sortStudent(); 
				break;
			case 9:
				exitFlag = true;
				System.out.println("화면종료");
				break;

			default:
				break;
			}
		}
	}
	


	// 1.학생정보추가(번호,이름,국어,영어,수학 사용자가 직접입력)
	private void insertStudent() {
		String name = randomName();
		int id = (int)(Math.random()*(100 - 1 + 1) + 1); 
		int kor = (int)(Math.random()*(100 - 40 + 1) + 40); 
		int eng = (int)(Math.random()*(100 - 40 + 1) + 40); 
		int math = (int)(Math.random()*(100 - 40 + 1) + 40); 
		String message = sc.insertStudent(id, name, kor, eng, math);
		System.out.println(message);
	}
	//2. 전체 학생 목록 출력
	private void printStudent() {
		List<Student> ls = sc.printStudent();
		//학생정보가 없을때
		if (ls.size() <= 0) {
			System.out.println("보여줄 학생정보 없습니다.");
			return; 
		}
		for (Student student : ls) {
			System.out.println(student);
		}
	}
	//3. 특정 학생 검색
	private void searchStudent() {
		System.out.println("번호:");
		int id = Integer.parseInt(scan.nextLine());
		System.out.println("이름:");
    String name = scan.nextLine();
    Student student = sc.searchStudent(id, name);
		System.out.println(student);
	}
	//4. 특정 학생 삭제
	private void deleteStudent() {
		System.out.println("번호:");
		int id = Integer.parseInt(scan.nextLine());
		System.out.println("이름:");
    String name = scan.nextLine();
    String message =  sc.deleteStudent(id, name);
    System.out.println(message);
	}
	//5. 특정 학생 정보 수정
	private void updateStudent() {
		System.out.println("이름:");
    String name = scan.nextLine();
    System.out.println("번호:");
    int id = Integer.parseInt(scan.nextLine());
    System.out.println("국어:");
    int kor = Integer.parseInt(scan.nextLine());
    System.out.println("영어:");
    int eng = Integer.parseInt(scan.nextLine());
    System.out.println("수학:");
    int math = Integer.parseInt(scan.nextLine());
    String message = sc.updateStudent(id, name, kor, eng, math);
    System.out.println(message);
	}
	//6. 총점 내림차순 정렬 및 석차 부여
	private void totalRankSortStudent() {
		List<Student> ls = sc.totalRankSortStudent();
		if (ls == null) {
			System.out.println("정렬할 객체가 없습니다.");
			return; 
		}
		for (Student student : ls) {
			System.out.println(student);
		}
	}
	//7. 사용자직접입력
	private void userInputStudent() {
		 System.out.println("이름:");
     String name = scan.nextLine();
     System.out.println("번호:");
     int id = Integer.parseInt(scan.nextLine());
     System.out.println("국어:");
     int kor = Integer.parseInt(scan.nextLine());
     System.out.println("영어:");
     int eng = Integer.parseInt(scan.nextLine());
     System.out.println("수학:");
     int math = Integer.parseInt(scan.nextLine());
     String message = sc.insertStudent(id, name, kor, math, eng);
     System.out.println(message);
	}
	//8. 번호순 정렬
	private void sortStudent() {
		List<Student> ls = sc.sortStudent();
		for (Student student : ls) {
			System.out.println(student);
		}
	}
	// 랜덤으로 이름생성하기
	public String randomName() {
		// Arrays.asList : 배열을 ArrayList<String>변환
		List<String> firstName = Arrays.asList("김", "이", "박", "최", "정", "강", "조", "윤", "장", "임", "한");
		List<String> secondName = Arrays.asList("가", "강", "건", "경", "고", "관", "광", "구", "규", "근", "기", "길", "실", "직", "흠",
		    "흔", "악", "람", "뜸", "권", "복", "심", "헌", "엽", "학", "개", "롱", "평", "늘", "늬", "랑", "얀", "향", "울", "련");
		// Collections.shuffle 랜덤으로 순서를 섞어주는 함수
		Collections.shuffle(firstName);
		Collections.shuffle(secondName);
		return firstName.get(0) + secondName.get(0) + secondName.get(1);
	}
}
// end of SV












