package exampleTest.chapter03;

import java.util.Scanner;

//메뉴를출력하고메뉴번호를누르면“OO메뉴입니다.”를출력하고,
//종료번호를누르면“프로그램이종료됩니다.“를출력하세요
public class Exam01 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("1.입력, 2.수정, 3.삭제, 4.조회, 7.종료");
		System.out.print("메뉴번호선택:");
		int no = Integer.parseInt(scan.nextLine());
		
		switch (no) {
		case 1:
			System.out.println("1.입력 메뉴입니다.");
			break;
		case 2:
			System.out.println("2.수정 메뉴입니다.");
			break;
		case 3:
			System.out.println("3.삭제 메뉴입니다.");
			break;
		case 4:
			System.out.println("4.조회 메뉴입니다.");
			break;
		case 7:
			System.out.println("7. 프로그램 종료입니다.");
			break;
		default:
			System.out.println("잘못 입력하였습니다.");
			break;
		}
	}

}
