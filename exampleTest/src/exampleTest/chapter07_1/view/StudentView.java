package exampleTest.chapter07_1.view;

import java.util.List;
import java.util.Scanner;
import exampleTest.chapter07_1.controller.StudentController;
import exampleTest.chapter07_1.model.Student;

public class StudentView {
	// 인멤
	private StudentController sc;
	private Scanner scan; 

	// 디생, 매생, 통합
	public StudentView() {
		sc = new StudentController();
		scan = new Scanner(System.in); 
	}

	// 겟터,셋터
	public StudentController getSc() {
		return sc;
	}

	public void setSc(StudentController sc) {
		this.sc = sc;
	}

  // 화면출력
	public void studentMenu() {
		boolean exitFlag = false;
		while (!exitFlag) {
			System.out.printf("1.학생 정보 출력, 2.학생 성적 출력, 3.성적 결과 출력, 4.학생정보로드, 5.학생정보검색, 6.종료\n");
			System.out.print(">>");
			int no = Integer.parseInt(scan.nextLine());
			switch (no) {
			case 1:
				System.out.printf("1.학생 정보 출력 \n");
				studentInfoPrint();
				break;
			case 2:
				System.out.printf("2.학생 성적 출력 \n");
				studentScorePrint();
				break;
			case 3:
				System.out.printf("3.성적 결과 출력 \n");
				studentPassPrint();
				break;
			case 4:
				System.out.printf("4.학생정보로드 \n");
				sc.studentLoad();
				break;
			case 5:
				System.out.printf("4.학생정보검색 \n");
				studentFind();
				break;
			case 6:
				System.out.printf("종료 \n");
				exitFlag = true;
				// 종료
				break;
			default:
				System.out.printf("잘못입력했습니다. 다시입력해주세요. \n");
				// 잘못입력했습니다. 다시입력해주세요.
				break;
			}
		}
	}

	// 1.학생정보출력
	public void studentInfoPrint() {
		List<Student> ls = sc.getLs();
		for (Student student : ls) {
			System.out.printf("%s\n",student);
		}
	}

	// 2.학생성적출력(총점, 평균)
	public void studentScorePrint() {
		double[] totalAverage = sc.studentScorePrint();
		System.out.printf("학생성적총점: %d점 \n",(int)totalAverage[0]);
		System.out.printf("학생성적평균: %.2f점 \n",totalAverage[1]);
	}
	
	//3.학생합격출력
	public void studentPassPrint() {
		String[] passArr = sc.studentPassPrint();
		for (String string : passArr) {
			System.out.printf("%s \n",string);
		}
	}
	
	//4.학생정보입력
	public void studentLoad() {
		sc.studentLoad();
	}
	
	//5.학생정보검색
	public void studentFind() {
		System.out.print("검색할 학생이름>>");
		String name = scan.nextLine();
		List<Student> findStudent = sc.studentFind(name);
		if (findStudent.size() <= 0) {
			System.out.printf("%s님은 찾을수 없음 \n",name);
			return; 
		}
		for (Student student : findStudent) {
			System.out.printf("%s\n",student);
		}
	}
}






