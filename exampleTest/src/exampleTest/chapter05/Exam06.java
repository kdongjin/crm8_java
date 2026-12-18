package exampleTest.chapter05;

import java.util.Iterator;

//10개 정수형배열만들고, 1~10 사이의 난수를 저장하고
//배열전체값과 최대값과 최소값을 출력
public class Exam06 {
	public static void main(String[] args) {
		//1. 10개 정수형배열생성
		int[] array = new int[10];
		
		//2. 1~10 사이의 난수저장
		for (int i = 0; i < array.length; i++) {
			array[i] = (int)(Math.random()*(10 - 1 + 1) + 1);
		}
		
		//3.배열전체값 출력
		for (int i = 0; i < array.length; i++) {
			System.out.printf("%4d",array[i]);
		}
		System.out.println();
		
		//4.최대값
		int max = Integer.MIN_VALUE;
		for (int i = 0; i < array.length; i++) {
			if (array[i] > max) {
				max = array[i]; 
			}
		}
		System.out.printf("최대값: %4d \n",max);
	}

}











