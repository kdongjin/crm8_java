package chapter13.p16;

public class MainTest {

	public static void main(String[] args) {
		// C객체를 생성하고, 멤버함수 cde 함수실행
		C c = new C();

		
		c.cde( new A() {
			@Override
			public void abc() {
				System.out.printf("오버라이딩함수 익명2 \n");
			}
		});

	}
}
