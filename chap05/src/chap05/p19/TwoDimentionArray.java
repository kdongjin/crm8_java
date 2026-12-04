package chap05.p19;

public class TwoDimentionArray {

	public static void main(String[] args) {
		// new int[]{1,2,3}
		// 2차원배열 int[][]{{1,2,3},{4,5,6}} 2행3열 배열을 선언한다.
		int[][] intArray = new int[][] {{1,2,3},{4,5,6}};
		
		//0행 ~ 1행
		for (int j = 0; j < intArray.length; j++) {
			System.out.printf("*** %d행 **** \n", j);
			// 1행 0~2
			for (int i = 0; i < intArray[j].length; i++) {
				System.out.printf("intArray[%d][%d] = %d \n",j,i,intArray[j][i]);
			}
		}
		
		System.out.printf("intArray.length = %d \n",intArray.length);
		System.out.printf("intArray[0].length = %d \n",intArray[0].length);
		System.out.printf("intArray[1].length = %d \n",intArray[1].length);
		
	}

}
