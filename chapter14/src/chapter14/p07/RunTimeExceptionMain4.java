package chapter14.p07;

import java.util.Arrays;

public class RunTimeExceptionMain4 {

	public static void main(String[] args) {
		// RunTimeException : 컴파일할때에는 에러가 발생하지 않음.
		// 실행할때 예외가 발생함.
		String data = "10!";
		try {
			int num = Integer.parseInt(data);
			System.out.printf("data = %s , num = %d \n", data, num);
		} catch (NumberFormatException e) {
			System.out.printf("형변환 예외발생 data = %s  예외발생내용 : %s \n",data, e.toString());
		} catch (Exception e) {
			System.out.printf("예외발생  %s \n", e.toString());
		}

		System.out.println("The end!");
	}

}
