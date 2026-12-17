package chapter16.p21;

public class GenericMethodBoundMain {

	public static void main(String[] args) {
		A a = new A(); 
		a.method1(new Integer(10));

		MyInterface mi = new MyInterface() {
			@Override
			public void print() {
				System.out.println("MyInterface 구현된 오버라이딩함수");
				
			}
		};
		
		a.method2(mi);
		a.method2(new MyInterface() {
			@Override
			public void print() {
				System.out.println("익명이너함수 구현된 오버라이딩된함수");
				
			}
		});
	}

}
