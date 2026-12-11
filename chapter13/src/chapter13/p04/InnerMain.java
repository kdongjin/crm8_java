package chapter13.p04;

import chapter13.p04.A.InnerA;

public class InnerMain {

	public static void main(String[] args) {
		//아우터클래스 a = new 아우터클래스();
		//아우터클래스.이너클래스 innera = 아우터클래스객체.new 이너클래스();
		A a = new A(10);
		//A.InnerA innerA = new InnerA();
		A.InnerA innera = a.new InnerA();
		innera.bcd();
		
		System.out.printf("InnerA.sa = %d \n", InnerA.sa);
		
	}
}
