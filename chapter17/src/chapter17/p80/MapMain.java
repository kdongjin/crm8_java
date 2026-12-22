package chapter17.p80;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MapMain {

	public static void main(String[] args) {
		// 1. 삽입 HashMap<K,V> 생성 추가 : [1,가나다], [2,나다라], [3,다라마]
		Map<Integer, String> map = new HashMap<Integer, String>();
		// map.put(new Integer(1), new String("가"));
		map.put(1, "가나다");
		map.put(2, "나다라");
		map.put(3, "다라마");
		System.out.printf("Map toString : %s \n", map.toString());

		// 2.다른 리스트를 현재 리스트 추가
		// {1=가나다, 2=나다라, 3=다라마} + {4=라마바, 5=마바사} =>{1=가나다, 2=나다라, 3=다라마, 4=라마바, 5=마바사}
		Map<Integer, String> map2 = new HashMap<Integer, String>();
		map2.put(4, "라마바");
		map2.put(5, "마바사");
		map.putAll(map2);
		System.out.printf("map.putAll(map2) : %s \n", map.toString());

		// 3 변경 {1=가나다, 2=나다라, 3=다라마, 4=라마바, 5=마바사} 2번째 2=나다라 -> 2=사자차
		map.replace(2, "사자차");
		System.out.printf("map.replace(2, 사자차) : %s \n", map.toString());

		// 4 변경 {1=가나다, 2=사자차, 3=다라마, 4=라마바, 5=마바사} 2번째 2=사자차 -> 2=자차아
		map.replace(3, "다라마", "자차아");
		System.out.printf("map.replace(3, 다라마, 자차아) : %s \n", map.toString());

		// 5.선택 내용을 가져온다. {1=가나다, 2=사자차, 3=자차아, 4=라마바, 5=마바사}  ->key 3을 가져와라.
		String value = map.get(3);
		System.out.printf("String value = map.get(3) : %s \n", value);

		// 6.선택 내용을 가져온다.(반복문을 모두가져와서 출력할것)
		//1) key => keySet으로 가져와서 Set으로 변경한다.
		Set<Integer> set = map.keySet();
		//2) 향상된 포문으로 값을 출력한다.
		for (Integer key : set) {
			String value2 = map.get(key);
			System.out.printf("{%d=%s} ",key,value2);
		}
		System.out.println();

	  // 7 containsKey(K) 체크하는 함수, containsValue(V)
		//{1=가나다, 2=사자차, 3=자차아, 4=라마바, 5=마바사} key객체가 3 존재하는지, Value객체가  "마바사" 
		System.out.printf("map.containsKey(3): %b \n",map.containsKey(3));
		System.out.printf("map.containsValue(마바사): %b \n", map.containsValue("마바사"));
		
		
	  //8. Map<Key,Value> => key객체를 keySet() 활용해서 Set으로 변경한다.
		//[1, 2, 3, 4, 5] 
		Set<Integer> set2 = map.keySet();
		System.out.printf("Set<Integer> set2 = map.keySet(): %s \n", set2.toString());

		//9. Map<Key,Value> => key객체와 value객체을 하나의쌍(Map.Entry<K,V>)으로 가져와서  Set으로 변경한다.
		//[1=가나다, 2=사자차, 3=자차아, 4=라마바, 5=마바사]
		Set<Map.Entry<Integer, String>> set3 = map.entrySet();
		System.out.printf("Set<Map.Entry<Integer, String>> set3 = map.entrySet(): %s \n", set3.toString());
		
		//10. 사이즈을 체크한다. 
		System.out.printf("map.size(): %d \n", map.size());
		
		
		//11.제거  [1=가나다, 2=사자차, 3=자차아, 4=라마바, 5=마바사]  key객체 2를 제거한다.
		map.remove(2); 
		System.out.printf("map.remove(2): %s \n", map.toString());
		
		//12.제거  [1=가나다, 3=자차아, 4=라마바, 5=마바사]  key객체, Value객체 기준으로 [3 ,자차아]를 제거한다.
		map.remove(3,"자차아"); 
		System.out.printf("map.remove(3,자차): %s \n", map.toString());
		
		//13. 전체제거
		map.clear();
		System.out.printf("map.clear(): %s \n", map.toString());
		
		//14. isEmpty()
		map.isEmpty();
		System.out.printf("map.isEmpty(): %b \n", map.isEmpty());
	
		//15. Map<key,value> => keySet() => Set<Key> => toArray() => Integer[]
		//1) keySet를 이용해서 set 변경한다.
		map.put(1, "가나다");
		map.put(2, "나다라");
		map.put(3, "다라마");
		Set<Integer> set5 = map.keySet(); 
		//2) Set에서 toArray(new Integer[0]) Integer[] 배열로 변경한다.
		Integer[] intArray = set5.toArray(new Integer[0]);
		//3)배열을 출력
		System.out.printf("Arrays.toString(intArray): %s \n", Arrays.toString(intArray));
		//4)키객체를 이용해서 Value값을 출력한다.
		for (int i = 0; i < intArray.length; i++) {
			Integer key = intArray[i]; 
			String value4 = map.get(key);
			System.out.printf("{%d=%s}",key,value4);
		}
		System.out.println();
		
		

	}
}
