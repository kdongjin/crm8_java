package chap02.p17;

public class OverflowTest {

	public static void main(String[] args) {
		// 수의 범위에서 오버플로우가 발생되었을때 계산방식
		// byte(1바이트: -128 ~ 127)
		int intData = 129; 
		byte byteData = (byte)intData;
		System.out.printf("byte byteData = %d \n", byteData);

	}

}
