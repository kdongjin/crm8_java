package abc.bcd;

public class A {
	//멤버변수
	private int m;
	private int n; 
	//디생,매생,this통합
	public A() {
		this(3,4);
	}
	public A(int m, int n) {
		super();
		this.m = m;
		this.n = n;
	}
	//멤버함수(getter,setter)
	public int getM() {
		return m;
	}
	public void setM(int m) {
		this.m = m;
	}
	public int getN() {
		return n;
	}
	public void setN(int n) {
		this.n = n;
	}
	//멤버함수(calculate, print)
	public int add() {
		return  m + n; 
	}
	@Override
	public String toString() {
		int m = this.getM();
		String strData = String.format("m + n = %d", add());
		return "A [m=" + m + ", n=" + n + " ," +strData+ "]";
	}
}









