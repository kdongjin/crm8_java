package chapter13.p14;

public class MainTest {

	public static void main(String[] args) {
		C c = new C() {
			@Override
			public void bcd() {
				System.out.printf("오버라이딩된 자식의 bcd()\n");
				cde();
			}
			public void cde() {
				System.out.printf("B 객체 멤버함수 cde()\n");
			}
		};
		
		c.bcd();
		
	
	}
}
