package chap02.p05;

public class LocalVariable2 {

	public static void main(String[] args) {
		// 지역변수 차이점 비교
		int numValue1 = 3; 
		
		if(numValue1 > 1){
			int numValue2 = 4;
			System.out.printf("지역변수 numValue1 = %d \n", numValue1);
			System.out.printf("지역변수 numValue2 = %d \n", numValue2);
		}

		System.out.printf("지역변수 numValue1 = %d \n", numValue1);
		//System.out.printf("지역변수 numValue2 = %d \n", numValue2);
	}

}
