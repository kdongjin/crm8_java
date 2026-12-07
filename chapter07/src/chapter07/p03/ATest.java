package chapter07.p03;

public class ATest {

	public static void main(String[] args) {
		//1. A 객체를 생성한다.
		A a = new A();
		
		//2. 멤버변수 m = 3, n = 4 저장한다.
		//a.setM(3);
		//a.setN(4);
		
		//3. 멤버변수 m, n 출력한다. 
		System.out.printf("a.m = %d \n", a.getM());
		System.out.printf("a.n = %d \n", a.getN());
		
		//4. 멤버함수 work1(), work2(value) 콜해서 사용한다. 
		a.work1();
		//a.work2(10);
	}

}
