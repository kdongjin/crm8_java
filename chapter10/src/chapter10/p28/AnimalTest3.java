package chapter10.p28;

public class AnimalTest3 {

	public static void main(String[] args) {
		Object o1 = new Animal();
		Object o2 = new Dog();
		Object o3 = new Cat();
		Object o4 = new Bird();
		
		
		// Animal 객체를 만들어서 m 멤버변수출력
		Animal a = new Animal();
		a.staticPrint();
		
		// Bird 객체를 만들어서 m 멤버출력(부모.정적메소드, 자식.정적메소드)
		Bird b = new Bird(); 
		b.staticPrint();
		
		
		// Animal a = new Bird() 부모참조변수 = 자식의 번지
		// 오버라이디잉을 하게되면 a.cry() //부모 cry() 자식의 cry()구현, 다형성구현
		//  a.m   자식.m
		Animal a2 = new Bird(); 
		a2.staticPrint();
		
		//부모것을 부르지 않고, 자식것을 콜한다. 
		//System.out.println("짹짹~~~"); 
		//System.out.println("Animals 소리내고있습니다.");
		a2.cry();
	}

}






