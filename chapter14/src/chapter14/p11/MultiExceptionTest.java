package chapter14.p11;

public class MultiExceptionTest {

	public static void main(String[] args) {
		// 두가지 이상에 예외가 발생한것을 처리
		
		try {
			System.out.println(3/0);
			int number = Integer.parseInt("20");
		} catch (NumberFormatException  | ArithmeticException e) {
			System.out.println("숫자변경및 연산 예외발생했습니다. ");
		} catch (Exception e) {
			System.out.printf("예외처리발생 %s \n",e.toString());
		} finally {
			System.out.println("프로그램 종료");
		}
	}
}
