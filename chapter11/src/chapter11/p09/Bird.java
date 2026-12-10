package chapter11.p09;

public class Bird extends Animal {
	public Bird(int no) {
		super(no);
	}

	@Override
	public void cry() {
		System.out.println("Bird cry()");
	}
	
}
