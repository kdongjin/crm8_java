package chapter07.p17;

public class FlexibleLength {

	public static void main(String[] args) {
		//가변인자란 함수명(1,2,3,4,5,6)   => 함수 매개변수(int a, int b, int c, int d, int e, int f)
		//가변인자란 함수명(1,2,3,4,5,6)   => 함수 매개변수(int... array)
		//가변인자란 함수명(1,2,3,4,5,6)   => 함수 매개변수(int[] array)
		//함수명(new int[]{1,2,3,4,5,6})   => 함수 매개변수(int[] array)
		FlexibleLength.method(1,2,3,4,5,6);
		FlexibleLength.method(new int[]{1,2,3,4,5,6});
		int[] array = new int[]{11,12,13,14,15,16};
		FlexibleLength.method(array);
		
		//문자열로 가변인수 처리
		FlexibleLength.method2("홍길동","저길동", "마길동", "규길동");

	}
	
	public static void method(int... array) {
		for (int i = 0; i < array.length; i++) {
			System.out.printf(" array[%d]=%3d ", i, array[i]);
		}
		System.out.println();
	}

	public static void method2(String... array) {
		for (int i = 0; i < array.length; i++) {
			System.out.printf(" array[%d]=%-7s ", i, array[i]);
		}
		System.out.println();
	}

}
