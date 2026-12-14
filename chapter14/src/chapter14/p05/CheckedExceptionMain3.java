package chapter14.p05;

import java.io.IOException;
import java.io.InputStreamReader;

public class CheckedExceptionMain3 {

	public static void main(String[] args) {
		//IOException 입력과 출력시 예외 발생
		InputStreamReader isr = new InputStreamReader(System.in);
		try {
			System.out.print("데이터를 입력하세요:");
			int data = isr.read();
			System.out.printf("data = %d \n",data);
		} catch (IOException e) {
			System.out.println("입력에 문제 발생하엿습니다.");
		}
		System.out.println("The end!");
	}

}
