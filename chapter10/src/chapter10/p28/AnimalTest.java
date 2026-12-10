package chapter10.p28;

public class AnimalTest {

	public static void main(String[] args) {
		
		Object a = new Animal();
		System.out.println(a.toString());
		System.out.println(a);  //a  == a.toString()
		
		
//		//부모는 모든 자식의 번지를 받을 수 있다.
//		Animal a1 = new Cat(10,20); //cry() 오버라이딩 (인스턴스 메소드영역 오버라이드)
//		a1.cry();  //Animal.cry() => Cat.cry() 
//		
//		Animal a2 = new Dog(10,30);
//		a2.cry(); 
//		
//		Animal a3 = new Bird(10, 40);
//		a3.cry();
	}

}
