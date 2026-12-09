package chapter10.p18;

public class MainTest2 {

	public static void main(String[] args) {
		// 부모객체잠조변수 = 자식걕체저장(업캐스팅)
		// 부모는 모든 자식의 번지를 받을 수 있다.
		A a = new B(10,20); //업캐스팅발생
		System.out.println(a.getM());
		
		//부인자타
		if (a instanceof B) {
			System.out.println(((B)a).getN());
		}else {
			System.out.println("a부모객체에는 B타입이 없어요");
		}
		
		a.abc();
		if(a instanceof B) {
			((B)a).bcd(); 
		}else {
			System.out.println("a부모객체에는 B타입이 없어요");
		}
	}
}
