package chapter14.p07;

public class RunTimeExceptionMain5 {

	public static void main(String[] args) {
		// RunTimeException : 컴파일할때에는 에러가 발생하지 않음.
		// 실행할때 예외가 발생함.
		
		String str = null;
		try {
			System.out.printf("str 두번째 위치 값 = %c \n", str.charAt(1));
		} catch (NullPointerException e) {
			System.out.printf("널포인터 예외발생함.\n");
		} catch (Exception e) {
			System.out.printf("예외발생 \n");
		}
		
		System.out.println("The end!");
	}

}
