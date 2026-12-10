package exampleTest.chapter01;

import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		// 이름, 성별, 나이, 키를입력받아
		// 각각의 값을 변수에담고 출력하세요.
		// 문자열에서특정문자를추출하고자할경우: charAt(위치) 활용
		
		//키보드에서 값을 입력받는기능
		Scanner scan = new Scanner(System.in); 
		
		System.out.print("이름을 입력하세요 : ");
		String name = scan.nextLine();
		
		System.out.print("성별을 입력하세요 (남/여) : ");
		String gender = scan.nextLine();

		System.out.print("나이를 입력하세요 : ");
		String strAge = scan.nextLine();
		int age = Integer.parseInt(strAge);

		System.out.print("키를 입력하세요(cm) : ");
		String strHeight = scan.nextLine();
		double height = Double.parseDouble(strHeight);

		System.out.print("문자 : ");
		String str = scan.nextLine();
		char data = str.charAt(0);  
		System.out.printf("%c unicode : %d \n",data, (int)data);
		
		
		
		System.out.printf("-이름: %s \n",name);
		System.out.printf("-성별: %s \n",gender);
		System.out.printf("-나이: %d \n",age);
		System.out.printf("-키: %.1f \n",height);
	}
}
