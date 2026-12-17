package chapter16.p08;

public class DoubleGenericMain {

	public static void main(String[] args) {
		GenericTwo gt = new GenericTwo();
		gt.setObj1(new String("겨울"));
		gt.setObj2(new Integer(10));

		String str = (String)gt.getObj1();
		Integer i = (Integer)gt.getObj2();
		
		//Generic 클래스 타입
		GenericTwo2<String,Integer> gt2 = new GenericTwo2<>();
		gt2.setT(new String("겨울"));
		gt2.setS(new Integer(10));
		
		String str2 = gt2.getT();
		Integer i2 = gt2.getS(); 
		
		
		
		System.out.println("The end!");
	}

}
