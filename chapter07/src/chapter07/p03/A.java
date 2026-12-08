package chapter07.p03;

public class A {
	// 멤버변수
	int m;
	int n;
	
	//디폴트생성자: 디생
	
	//매개변수 있는생성자: 매생
	public A(int m, int n) {
		super();
		System.out.println("매개변수 있는 생성자");
		this.m = m;
		this.n = n;
	}

	//멤버함수(getter, setter)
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

  //멤버함수(출력함수:toString())
	@Override
	public String toString() {
		return "A [m=" + m + ", n=" + n + "]";
	}
	
	//멤버함수(계산함수: m값을 이용해서 구구단 출력)
	public void work1() {
		//지역변수
		int value = 100; 
		System.out.printf("지역변수 value = %d \n",value);
		//this.m단을 출력(1 ~ 9)
		for (int i = 1; i < 10; i++) {
			System.out.printf(" %d * %d = %d \n",this.m, i, this.m * i);
		}
	}
	
	//멤버함수(계산함수: m * n + value 출력하는기능
	public void work2(int value) {
		System.out.printf(" %d * %d + %d = %d \n",m, n, value, m * n + value);
	}
}








