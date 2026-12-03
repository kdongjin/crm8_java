package chap04.p05;

public class IfElseControl {

	public static void main(String[] args) {
		// 제어문 2번방식 if(){}else{}
		if (5 < 3) {
			System.out.printf("%s \n","실행1");
		} else {
			String str = "실행2";
			System.out.printf("%s \n",str);
		}
		
		int num1 = 10, num2 = 5, num3 = 0; 
		
		if (num1 > num2) {
			num3 = 20; 
		} else {
			num3 = 30; 
		}
		
		//삼항연사자로 표현
		num3 = (num1 > num2)?(20):(30);
		
		System.out.printf("num1 = %d, num2 = %d, num3 = %d \n", num1, num2, num3);
		
		
		System.out.printf("%s \n","The end");
	}
}







