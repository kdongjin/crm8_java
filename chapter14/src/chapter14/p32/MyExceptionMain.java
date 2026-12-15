package chapter14.p32;

public class MyExceptionMain {

	public static void main(String[] args) {
		// A 객체를 생성하고, 자신의 만든 예외처리방식을 활용
		try {
			A a = new A(90);
			a.checkScore();
			
			a.setScore(200);
			//a.checkScore();
			
			a.setScore(-10);
			a.checkScore();
		} catch (MinusException | OverException e) {
			System.out.printf("message : %s \n",e.getMessage());
			System.out.printf("message : %s \n",e.toString());
			e.printStackTrace();
		} catch (Exception e) {
			System.out.printf("message : %s \n",e.getMessage());
			System.out.printf("message : %s \n",e.toString());
			e.printStackTrace();
		} 
		
		System.out.println("The end");

	}

}
