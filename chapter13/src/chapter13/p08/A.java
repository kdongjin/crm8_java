package chapter13.p08;

public class A {
	//멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private int a = 10; 
	private static int sa = 20;
	//생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public A() {
		this(0);
	}
	public A(int a) {
		super();
		this.a = a;
	}
	static {
		sa = 21; 
	}
	//멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public int getA() {
		return a;
	}
	public void setA(int a) {
		this.a = a;
	}
	public static int getSa() {
		return sa;
	}
	public static void setSa(int sa) {
		A.sa = sa;
	}
	@Override
	public String toString() {
		return "A [a=" + a + "]";
	}
  //정적멤버이너클래스
	static class StaticInnerA{
		private int sia = 10; 
		public static int ssia = 20; 
		//인스턴스멤버함수
		public void bcd() {
			//System.out.printf("Outer a = %d \n", a);
			System.out.printf("Outer sa = %d \n", sa);
			//System.out.printf("Outer getA() = %d \n", getA());
			System.out.printf("Outer getSa() = %d \n", getSa());
			System.out.printf("StaticInnerA 인멤변 sia = %d \n", sia);
			System.out.printf("StaticInnerA 정멤변 ssia = %d \n", ssia);
		}
	}
}










