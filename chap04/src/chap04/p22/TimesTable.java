package chap04.p22;

public class TimesTable {

	public static void main(String[] args) {
		// 구구단 작성하기 
		// 1. 5단작성하기   5 * 1 = 5, 5 * 2 = 10,~~~~ 5 * 9 = 45
		// 2. 1단 ~ 9단 
		for (int dan = 1; dan < 9+1; dan++) {
			System.out.printf("*** %d단 ***\n",dan);
			
			for (int i = 1; i < 9+1; i++) {
				System.out.printf("%d * %d = %d \n", dan, i, dan*i);
			}
			System.out.println();
		}

	}
}
