package chapter16.p21;

interface MyInterface{
	//멤변(정적멤버상수:명시적초기값)
	//생성자없음(힙영역 객체를 만들수 없다)
	//멤함(추상메소드,디폴트메서드, 정적메소드)
	public abstract void print();
}

public class A {
	//멤버함수(제네릭 메서드: 타입제한)
	public <T extends Number> void method1(T t) {
		System.out.printf("%s \n",t.toString());
	}
	
	public <T extends MyInterface> void method2(T t) {
		t.print();
	}
}
