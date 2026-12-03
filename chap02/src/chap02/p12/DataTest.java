package chap02.p12;

public class DataTest {

	public static void main(String[] args) {
		// 실수형범위 한도 테스트 (float) : 소숫점자리수 대략 6자리 정밀도
		float fData = 1.12345678901234567890f;
		System.out.printf("fData = %.10f \n",fData);

		// 실수형범위 한도 테스트 (double) : 소숫점자리수 대략 15자리 정밀도
		double dData = 1.12345678901234567890;
		System.out.printf("dData = %.30f \n",dData);

	}

}
