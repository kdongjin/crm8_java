package chapter16.p28;

public class Parent {
	//메소드(인메=>제네릭메소드 타입범위제한)
	public <T extends Number> void print(T t) {
		System.out.println(t.toString());
	}
}

class Chile extends Parent{
	
}
