package bcd.cde;

import abc.bcd.*;

public class B extends A{
	
	public B() {
		A a = new A(); 
		
	}
	
	public static void main(String[] args) {
		// 다른페키지에 있는(abc,bcd.A가져와서 객체를 만들고 실행한다)
		A a = new A();
	
		System.out.println(a.toString());
		
		A a2 = new A(30, 40);
		System.out.println(a2.toString());
		
	}

}
