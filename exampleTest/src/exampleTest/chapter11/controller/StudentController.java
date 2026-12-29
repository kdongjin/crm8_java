package exampleTest.chapter11.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import exampleTest.chapter11.model.Student;

public class StudentController {
	private List<Student> ls;

	public StudentController() {
		this.ls = new ArrayList<Student>();
	}

	// 1.학생정보추가
	public String insertStudent(int id, String name, int kor, int eng, int math) {
		Student student = new Student(id, name, kor, eng, math);
		//중복체크
		boolean findFlag = ls.contains(student);
		if (findFlag == true) {
			return "중복된학생정보임 :"+student.toString();
		}
		
		boolean flag = ls.add(student);
		if (flag == false) {
			return "학생입력실패";
		}
		return "학생입력성공";
	}

  //2. 전체 학생 목록 출력
	public List<Student> printStudent() {
		return ls; 
	}
  
	//3. 특정 학생 검색
	public Student searchStudent(int id, String name) {
		Student s = new Student(id, name); 
		int index = ls.indexOf(s);
		if (index == -1) {
			return null; 
		}
		return ls.get(index); 
	}

  //4. 특정 학생 삭제
	public String deleteStudent(int id, String name) {
		Student s = new Student(id, name); 
		int index = ls.indexOf(s);
		if (index == -1) {
			return "삭제할 학생정보가 없습니다."; 
		}
		ls.remove(index); 
		return "학생삭제성공"; 
	}

	//5. 특정 학생 정보 수정
	public String updateStudent(int id, String name, int kor, int eng, int math) {
		Student s = new Student(id, name);
		int index = ls.indexOf(s);
		if (index == -1) {
			return "수정할 학생정보가 없습니다.";
		}
		Student updateStu = ls.get(index);
		updateStu.setKor(kor);
		updateStu.setEng(eng);
		updateStu.setMath(math);
		updateStu.setTotal(kor + eng + math);
		updateStu.setAvg((double)updateStu.getTotal() / Student.SUBJECT_COUNT);
		
		return String.format("%s 수정완료",updateStu); 
	}

	//6. 총점 내림차순 정렬 및 석차 부여
	public List<Student> totalRankSortStudent() {
		if (ls == null || ls.isEmpty()) {
			return null; 
		}
		//총점으로정렬 (현재: id순으로 정렬이 가능)
		Collections.sort(ls, new Comparator<Student>() {
			@Override
			public int compare(Student o1, Student o2) {
				//1차정렬
				int result = o2.getTotal() - o1.getTotal();
				if(result != 0) {
					return result; 
				}
				//2차정렬
				return o2.getId() - o1.getId();
			}
		});
		int rankCount = 1; 
		for (int i = 0; i < ls.size(); i++) {
			//맨처음에서 제외, 점수가 같으면 rankCount 증가시키지 않는다.
			//if(i > 0 && ls.get(i).getTotal() < ls.get(i-1).getTotal()) {
			//	rankCount = i + 1; 
			//}
			if (i > 0 && ls.get(i).getTotal() == ls.get(i-1).getTotal()) {
				rankCount = rankCount - 1; 
			}
			ls.get(i).setRank(rankCount);
			rankCount++; 
		}
		return ls; 
	}
	
	//8. 번호순 정렬
	public List<Student> sortStudent() {
		//번호순으로정렬: @Override compareTo 
		Collections.sort(ls);
		return ls; 
	}


}









