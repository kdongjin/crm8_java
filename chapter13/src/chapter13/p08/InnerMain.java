package chapter13.p08;

import chapter13.p08.A.StaticInnerA;

public class InnerMain {

	public static void main(String[] args) {
		//인스턴스멤버이너클래스를 객체를 생성시키는 방법
		//아우터클래스 a = new 아우터클래스();
		//아우터클래스.이너클래스 b = 아우터클래스객체.new 이너클래스();
		
		//정적멤버클래스를 객체를 생성시키는 방법
		//아우터클래스.이너클래스 a = new 아우터클래스.이너클래스();
		A.StaticInnerA sia = new A.StaticInnerA();
		sia.bcd();
		System.out.printf("StaticInnerA.ssia = %d \n",StaticInnerA.ssia);

	}

}
