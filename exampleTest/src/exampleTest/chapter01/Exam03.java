package exampleTest.chapter01;

import java.util.Scanner;

public class Exam03 {

	public static void main(String[] args) {
		// 가로: 13.5
		// 세로: 41.
		Scanner scan = new Scanner(System.in);
		System.out.print("가로: ");
		double width = Double.parseDouble(scan.nextLine()); 
		System.out.print("세로: ");
		double height = Double.parseDouble(scan.nextLine()); 
		
		Rectangle rectangle = new Rectangle(width, height);
		System.out.println(rectangle.toString());
		
		scan.close();
	}

}
