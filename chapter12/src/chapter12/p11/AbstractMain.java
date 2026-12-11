package chapter12.p11;

public class AbstractMain {

	public static void main(String[] args) {
		// 원래는 B 클래스를 설게하고, A를 상속받아서 구현통해서 객체생성
		B b = new B(); 
		// 추상클래스는 절대로 스스로 객체를 생성할 수 없다.
		//A a = new A(); 
		
		//부모객체참조변수 = 자식(B)객체번지
		A a = new B(); 
		a.abc();   //부모에 있는 abc()불러지는게 아니고 자식 abc()콜이된다.
		
		//부모객체참조변수 = 자식(익명)객체번지
		A a2 = new A() {
			@Override
			public void abc() {
				System.out.printf("추상메소드를 구현한 익명 abc()함수 \n");
			}
		};
	
		a2.abc();
		
		
	}

}
