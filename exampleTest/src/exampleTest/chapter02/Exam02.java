package exampleTest.chapter02;

import java.util.Scanner;

//키보드로입력받은
// 하나의정수가양수이면“양수다”, 양수가아닌경우중에서0이면“0이다”, 0이아니면“음수다”를출력하세요.
public class Exam02 {
	public static void main(String[] args) {
		//1.키보드로 부터 입력받는다.
		Scanner scan = new Scanner(System.in);
		System.out.print("정수:");
		String data = scan.nextLine(); 
		
		try {
			//2.입력받은문자열을 정수로 형변환
			int number = Integer.parseInt(data);
			
			//3. 숫자양수이면 양수, 0이면 0, 0이 아니면 음수
			if (number > 0) {
				System.out.printf("number : %d => %s \n",number,"양수");
			} else if(number == 0) {
				System.out.printf("number : %d => %s \n",number,"0");
			} else {
				System.out.printf("number : %d => %s \n",number,"음수");
			}
		} catch (NumberFormatException e) {
			System.out.printf("고객님. 미워요. 제발 부탁드려요. 장난치지마세요.! \n");
		} catch (Exception e) {
			System.out.printf("죄송합니다. 예외발생입니다. 빨리 조치하겠습니다.! \n");
		}
		
		//4. 종료
		scan.close();
		System.out.println("The end!");
	}

}














