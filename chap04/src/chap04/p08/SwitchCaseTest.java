package chap04.p08;

public class SwitchCaseTest {

	public static void main(String[] args) {
		// switch case : 기본타입(정수 4, 실수형 2, 문자 1, 부울형 1, ), 객체타입(문자열)
		// 정수형, 문자형(변수, 수식, 상수), 문자열
		// 실수형안됨. 부울형안됨
		// 1 => A학점, 2 => B학점, 3 =>C학점, 4 =>D학점, 그이외 => F학점 
		String score = "1";
		switch (score) {
		case "1":
			System.out.printf("%s => A학점 \n",score);
			break; 
		case "2":
			System.out.printf("%s => B학점 \n",score);
			break;
		case "3":
			System.out.printf("%s => C학점 \n",score);
			break;
		case "4":
			System.out.printf("%s => D학점 \n",score);
			break;
		default:
			System.out.printf("%s => F학점 \n",score);
			break; 
		}
		
		System.out.println("The end");
	}

}
