package chapter15.p32;

public class ReturnMain {

	public static void main(String[] args) {
		// return 무엇일까?
		//1. 함수를 시작하고 => 돌아가라. 끝났다. 돌려주는값(9가지타입 + void)
		//2. 함수안 에서만 사용한다.
		//3. 함수실행할려면 누군가가 그 함수를 불러줘야된다. 
		//4. main() jvm 불러준다.
		System.out.println(1);
		System.out.print(1+"\n");
		sum(10);
		//System.out.printf("sumValue = %d \n", sumValue);
		
	}
	
	public static void sum(int num) {
		int sumValue = 0;
		for (int i = 0; i < num+1; i++) {
			if(i == 5) {
				return; 
			}
			sumValue = sumValue + i;
		}
		return;
	}
}
