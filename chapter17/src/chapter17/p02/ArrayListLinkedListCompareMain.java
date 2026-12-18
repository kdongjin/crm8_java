package chapter17.p02;

import java.util.ArrayList;
import java.util.LinkedList;

public class ArrayListLinkedListCompareMain {

	public static void main(String[] args) {
		// ArrayList와 LinkedList 삽입 속도차이
		ArrayList<Integer> al = new ArrayList<Integer>();
		LinkedList<Integer> ll = new LinkedList<Integer>();

		// ArrayList 속도체크 (나노초)
		long startTime = System.nanoTime();
		for (int i = 0; i < 10_000; i++) {
			al.add(0, new Integer(i));
		}
		long stopTime = System.nanoTime();
		System.out.printf("추가실행되는시간 ArrayList = %d \n", stopTime - startTime);

		// LinkedList 속도체크
		startTime = System.nanoTime();
		for (int i = 0; i < 10_000; i++) {
			ll.add(0, new Integer(i));
		}
		stopTime = System.nanoTime();
		System.out.printf("추가실행되는시간 LinkedList= %d \n", stopTime - startTime);

		// ***********************************************************************
		// 검색하는시간체크 ArrayLsit
		startTime = System.nanoTime();
		for (int i = 0; i < al.size(); i++) {
			Integer value = al.get(i);
		}
		stopTime = System.nanoTime();
		System.out.printf("검색실행되는시간 ArrayList = %d \n", stopTime - startTime);

		// 검색하는시간체크 LinkedList 속도체크
		startTime = System.nanoTime();
		for (int i = 0; i < ll.size(); i++) {
			Integer value = ll.get(i);
		}
		stopTime = System.nanoTime();
		System.out.printf("검색실행되는시간 LinkedList= %d \n", stopTime - startTime);

		// ***********************************************************************
		// 삭제하는시간체크 ArrayLsit
		startTime = System.nanoTime();
		for (int i = 0; i < al.size(); i++) {
			al.remove(0);
		}
		stopTime = System.nanoTime();
		System.out.printf("삭제실행되는시간 ArrayList = %d \n", stopTime - startTime);

		// 삭제하는시간체크 LinkedList 속도체크
		startTime = System.nanoTime();
		for (int i = 0; i < ll.size(); i++) {
			ll.remove(0);
		}
		stopTime = System.nanoTime();
		System.out.printf("삭제실행되는시간 LinkedList= %d \n", stopTime - startTime);

	}

}
