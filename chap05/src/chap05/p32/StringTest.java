package chap05.p32;

public class StringTest {

	public static void main(String[] args) {
		// 사용자가 정의 문자열객체, 상수문자열 객체 테스트
		String str = new String("홍길동");
		String str1 = new String("홍길동");
		String str2 = "홍길동";
		String str3 = "홍길동";
		
		
		//출력
		System.out.printf("str = %s \n", str);
		System.out.printf("str1 = %s \n", str1);
		System.out.printf("str2 = %s \n", str2);
		System.out.printf("str3 = %s \n", str3);
		
		//주소출력
		System.out.printf("str 주소 = %d \n", System.identityHashCode(str));
		System.out.printf("str1 주소 = %d \n", System.identityHashCode(str1));
		System.out.printf("str2 주소 = %d \n", System.identityHashCode(str2));
		System.out.printf("str3 주소 = %d \n", System.identityHashCode(str3));
		
	}

}
