package chap02.p19;

public class DataOperator {

	public static void main(String[] args) {
		//  int =  byte + byte (-128 ~ 127)
		byte byteData1 = 10; 
		byte byteData2 = 20;
		int intSum = byteData1 + byteData2;
		System.out.printf("%d = %d + %d \n", intSum , byteData1, byteData2);

		//  int =  short + short (-32,768 ~ 32_767)
		short shortData1 = 10; 
		short shortData2 = 20;
		int intSum2 = shortData1 + shortData2;
		System.out.printf("%d = %d + %d \n", intSum2 , shortData1, shortData2);
		
		// 자바 int =  int / int   3 = 10 / 3
		// 자바스크립트에서는          3.33333 = 10 / 3
		float floatData = 10 / 3.0f; 
		System.out.printf("%f = %d / %d \n", floatData , 10, 3);
	}

}
