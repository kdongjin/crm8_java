package chapter10.p18;

public class A {
	//멤변(인멤,정멤)
	private int m; 
	//생성자(디생,매생,this통합,부모생성자책임)
	public A() {
		this(0);
	}
	public A(int m) {
		super();
		this.m = m;
	}
	//멤함(인멤함,정멤함,오버로딩,연산,출력,겟터,셋터)
	public int getM() {
		return m;
	}
	public void setM(int m) {
		this.m = m;
	}
	public void abc() {
		System.out.println("A클래스에 있는 abc() 함수입니다.");
	}
	@Override
	public String toString() {
		return "A [m=" + m + "]";
	}
}
