package exampleTest.chapter01;

import java.util.Scanner;

public class Exam05 {

	public static void main(String[] args) {
		//키보드로 문자하나를 입력받아 그 문자의 정수값(유니코드)을 출력하세요
		Scanner scan = new Scanner(System.in);
		System.out.print("문자한개입력:");
		String strData = scan.nextLine();
		char charData = strData.charAt(0);
		
		System.out.printf("첫번째문자 : %c \n", charData);
		System.out.printf("%c 유니코드 : %d \n",charData, (int)charData);
	}

}
