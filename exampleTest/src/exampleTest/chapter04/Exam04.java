package exampleTest.chapter04;

import java.util.Scanner;

//별표가 입력한값 갯수만큼 출력되도록 구현하세요
public class Exam04 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int num = 0; 
		
		//2. 무한루프
		while (true) {
			//1.별표의 갯수입력(1개이상 입력요청)
			System.out.print("별표정수입력(1이상):");
			try {
				num = Integer.parseInt(scan.nextLine());
			} catch (Exception e) {
				System.out.println("숫자패턴이 아닙니다.");
				continue; 
			}
			if(num >= 1) {
				break; 
			}
			System.out.println("올바른숫자값을 입력해주세요.");
		}
		System.out.printf("별표갯수 : %d \n", num);
		for (int i = 0; i < num; i++) {
			//1 별표 1개, 4 별표4개
			for (int j = 0; j < i+1; j++) {
				System.out.printf("%c",'*');
			}
			System.out.println();
		}
		System.out.println("The end");
	}

}





