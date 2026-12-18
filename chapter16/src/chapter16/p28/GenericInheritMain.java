package chapter16.p28;

public class GenericInheritMain {
	public static void main(String[] args) {
		//부모클래스 선언하고, 제네릭멤버함수 사용
		Parent parent = new Parent();
		parent.<Integer>print(new Integer(10));
		parent.print(20);
		
		//parent.<String>print(new String("abc"));
		//자식클래스 선언하고, 제네릭멤버함수 사용
		Chile chile = new Chile(); 
		chile.print(30);
		

	}

}
