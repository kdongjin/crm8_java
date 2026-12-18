package exampleTest.chapter05;

//로또번호자동생성프로그램을작성하는데중복값없이출력하세요
public class Exam07 {

	public static void main(String[] args) {
		//1. 로또배열선언(사이즈: 6)
		int[] lotto = new int[6];
		int number = 0; 
		
		for (int i = 0; i < lotto.length; i++) {
			//5.무한반복문(중복되지않는 숫자가 나올때까지 무한반복
			while (true) {
				//2. 랜던값을 발생시켜서 저장한다.(1~45)
				number = (int)(Math.random()*(45 - 1 + 1) + 1);
				
				//3. 중복이 있는지 확인한다.
				boolean findFlag = false;
				for (int j = 0; j < lotto.length; j++) {
					if(number == lotto[j]) {
						findFlag = true;
						break; 
					}
				}
				//4. 중복이 발생이되면 다시 랜덤값을 추출
				if(findFlag == false) {
					break; 
				}
			}
   		//6. 해당되는 배열에 저장한다.
			lotto[i] = number; 
		}

		//7. 로또번호 출력
		for (int i = 0; i < lotto.length; i++) {
			System.out.printf("%5d", lotto[i]);
		}
	}

}






