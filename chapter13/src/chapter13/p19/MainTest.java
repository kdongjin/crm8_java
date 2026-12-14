package chapter13.p19;

public class MainTest {

	public static void main(String[] args) {
		//자 = 자 C객체를 생성해서 bcd() 함수를 사용
		C c = new C(); 
		c.bcd();
		
		//부 = 자
		A.B b = new C(); 
		b.bcd();
		
		//부 = 익명(자)이너클래스
		A.B b2 = new A.B() {
			@Override
			public void bcd() {
				System.out.printf("익명 오버라이딩 bcd함수 \n");
			}
		};
		b2.bcd();
		
		
		
		

	}

}
