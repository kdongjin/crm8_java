package chap05.p20;

public class TwoDimentionArray {

	public static void main(String[] args) {
		// new int[]{1,2,3}
		// 2차원배열 int[][]{{1,2,3},{4,5,6}} 2행3열 배열을 선언한다.
		int[][] intArray = {{1,2,3},{4,5,6}};

		int[][] ia = new int[2][];
		ia[0] = new int[] {1,2,3};
		ia[1] = new int[] {4,5,6}; 
	}

}
