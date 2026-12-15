package chapter14.p14;

import java.io.IOException;
import java.io.InputStreamReader;

public class ResourceCloseTest2 {

	public static void main(String[] args) {
		//try with resource 이용해서 자원반납
		int number = 0;
		
		try(InputStreamReader isr = new InputStreamReader(System.in)) {
			System.out.print("한문자를 입력해주세요:");
			number = isr.read();
			System.out.printf("입력한값은 : %d \n",number);
		} catch (IOException e) {
			System.out.println("입출력 예외가 발생했습니다. ");
		} catch (Exception e) {
			System.out.printf("예외가 발생했습니다. %s \n",e.toString());
		} 

		System.out.println("The end!");
	}
}
