package chapter11.p09;

public class Dog extends Animal {
	public Dog(int no) {
		super(no);
	}

	@Override
	public void cry() {
		System.out.println("Dog cry() 함수입니다.");
		
	}

}
