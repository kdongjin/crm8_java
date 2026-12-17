package chapter16.p06;

public class GenericMain {

	public static void main(String[] args) {
		Apple apple = new Apple();
		Pencil pencil = new Pencil(); 
		
		//Goods 에 Apple, Pencil 등록한다.
		Goods<Apple> goods = new Goods<Apple>(apple); 
		goods.setT(apple);
		Apple apple3 = goods.getT();
		
		Goods<Pencil> goods3 = new Goods<Pencil>(pencil);
		goods3.setT(pencil);
		Pencil pencile3 = goods3.getT(); 
		//Apple apple4 = (Apple)goods3.getObject(); 
		
		//모든클래스를 만들지 않고, Object 멤버변수로 하게되면, 한개만 생성하면된다.
		//문제점: 다운캐스팅, 해당크래스가 아니면, ClassCastException 발생
		//Object 대신에 generic 다운캐스팅과, ClsssCastException 발생하지 않음
	
		Goods<String> goods4 = new Goods<String>("좋아해");
		goods4.setT(new String("나도 좋아해"));
		String str = goods4.getT();
	
	}

}










