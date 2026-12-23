package exampleTest.chapter07;

import java.util.HashSet;
import java.util.Set;

public class Run {
	//상수(커트라인: 60)
	public static final int CUT_LINE;
	static {
		CUT_LINE = 60; 
	}
	
	public static void main(String[] args) {
		
		// ==========학생 정보 출력========== 
		/*이름 : 김길동 / 과목 : 자바 / 점수 : 100 
		이름 : 박길동 / 과목 : 디비 / 점수 : 50 
		이름 : 이길동 / 과목 : 화면 / 점수 : 85 
		이름 : 정길동 / 과목 : 서버 / 점수 : 60 
		이름 : 홍길동 / 과목 : 자바 / 점수 : 20*/
		
		//1.학생정보입력 Set으로 관리
		//ArrayList<Student>, HashSet<Student>, HashMap<Integer,Student>, 배열
		Set<Student> set = new HashSet<Student>();
		Student[] stuArray = new Student[5];
		//stuArray[0] = new Student(1, "김길동", "자바", 100);
		
		set.add(new Student(1, "김길동", "자바", 100));
		set.add(new Student(2, "박길동", "디비", 50));
		set.add(new Student(3, "이길동", "화면", 85));
		set.add(new Student(4, "정길동", "서버", 60));
		set.add(new Student(5, "홍길동", "자바", 20));
		set.add(new Student(5, "구길동", "자바", 20));
		
		//2.학생정보출력
		System.out.println("==========학생 정보 출력==========");
		
		for (Student student : set) {
			System.out.printf("%s",student);
		}
		
		//==========학생 성적 출력========== 
		/*학생 점수 합계 : 315 
		학생 점수 평균 : 63.0 */
		int total = 0; 
		for (Student student : set) {
			total = total + student.getScore(); 
		}
		System.out.println("==========학생 성적 출력==========");
		System.out.printf("학생 점수 합계 : %d \n",total);
		System.out.printf("학생 점수 평균 : %.1f \n",total/(double)(set.size()));
		
		/*==========성적 결과 출력========== 
				김길동학생은 통과입니다. 
				박길동학생은 재시험 대상입니다. 
				이길동학생은 통과입니다. 
				정길동학생은 통과입니다. 
				홍길동학생은 재시험 대상입니다. */	
		System.out.println("==========성적 결과 출력==========");
		for (Student student : set) {
			if (student.getScore() >= Run.CUT_LINE) {
				System.out.printf("%s학생은 통과입니다. \n",student.getName());
			} else {
				System.out.printf("%s학생은 재시험 대상입니다. \n",student.getName());
			}
		}
	}
}







