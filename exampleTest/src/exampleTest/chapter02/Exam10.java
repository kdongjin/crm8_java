package exampleTest.chapter02;

import java.util.Scanner;

//A, B, C 사원의 연봉을입력받고각사원의연봉과인센티브를포함한연봉을계산하여출력하세요.
//인센티브포함급여가3000만원이상이면“3000 이상“, 미만이면“3000 미만”을출력하세요.
//(A 사원의인센티브: 0.4 / B 사원의 인센티브: 없음/ C 사원의인센티브: 0.15)
public class Exam10 {
	public static final double[] INCENTIVE_ARRAY = new double[] {0.4,0.0,0.15}; 
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		try {
		//1. A, B, C사원 연봉입력
			System.out.print("A사원연봉:");
			double salaryA = Double.parseDouble(scan.nextLine());
			System.out.print("B사원연봉:");
			double salaryB = Double.parseDouble(scan.nextLine());
			System.out.print("C사원연봉:");
			double salaryC = Double.parseDouble(scan.nextLine());
			//2. 인센티브가 포함된 급여계산
			double salaryaSum = salaryA + salaryA * INCENTIVE_ARRAY[0]; 
			double salarybSum = salaryB + salaryB * INCENTIVE_ARRAY[1]; 
			double salarycSum = salaryC + salaryC * INCENTIVE_ARRAY[2]; 
			//3. 출력
			System.out.printf("A사원의 연봉 : %.2f / %.2f \n %s \n",salaryA,salaryaSum,
					(salaryaSum > 30_000_000.0)?("3000천만원이상"):("3000천마원미만") );
			System.out.printf("B사원의 연봉 : %.2f / %.2f \n %s \n",salaryB,salarybSum,
					(salarybSum > 30_000_000.0)?("3000천만원이상"):("3000천마원미만") );
			System.out.printf("C사원의 연봉 : %.2f / %.2f \n %s \n",salaryC,salarycSum,
					(salarycSum > 30_000_000.0)?("3000천만원이상"):("3000천마원미만") );
		} catch (Exception e) {
			System.out.println("예외가 발생했습니다.");
			e.printStackTrace();
		} finally {
			if (scan != null) {
				scan.close();
			}
		}
		
		System.out.println("The end");
	}

}










