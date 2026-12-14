package chapter14.p05;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class CheckedExceptionMain4 {

	public static void main(String[] args) {
		//FileNotFoundException : 해당되는 파일을 찾을수 없을경우 발생
		try {
			FileInputStream fis = new FileInputStream("text.txt");
			System.out.println("파일을 잘 찾았습니다.");
		} catch (FileNotFoundException e) {
			System.out.println("해당되는 파일을 찾을 수 없습니다.");
		}
		
		System.out.println("The end!");
	}

}
