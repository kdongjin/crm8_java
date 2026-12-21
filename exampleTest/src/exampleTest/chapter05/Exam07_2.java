package exampleTest.chapter05;

import java.util.HashSet;
import java.util.Set;

public class Exam07_2 {

	public static void main(String[] args) {
		//로또번호 당첨기
		Set<Integer> lottoSet = new HashSet<Integer>(); 
		
		while (true) {
			//1.랜덤추출
			int number = (int)(Math.random()*(45 - 1 + 1) + 1);
			//2.set데이터를 추가(중복체크필요없음)
			lottoSet.add(number); 
			//3.등록된 사이즈 6이면 종료
			if (lottoSet.size() == 6) {
				break; 
			}
		}
		
		//4.로또번호출력
		for (Integer integer : lottoSet) {
			System.out.printf("%-4d",integer);
		}
		//5.프로그램종료
		System.out.println("\nThe end!");
	}

}






