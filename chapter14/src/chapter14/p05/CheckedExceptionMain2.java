package chapter14.p05;

public class CheckedExceptionMain2 {

	public static void main(String[] args) {
		//ClassNotFoundException : 해당되는 클래스를 못 찾으면 예외발생
		try {
			Class classObj = Class.forName("java.lang.Kdj");
		} catch (ClassNotFoundException e) {
			//System.out.println("해당되는 클래스가 존재하지 않습니다.");
			System.out.println("처리완료되었습니다,");
		}
		
		System.out.println("The end!");
	}

}
