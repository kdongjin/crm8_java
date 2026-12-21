package chapter17.p02;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListMain3 {

	public static void main(String[] args) {
		// 1. 삽입 ArrayList 생성 추가 : 가, 나, 다, 라, 마, 바, 사
		ArrayList<String> al = new ArrayList<String>();
		al.add("가");
		al.add("나");
		al.add("다");
		al.add("라");
		al.add("마");
		al.add("바");
		al.add("사");
		System.out.printf("list toString : %s \n", al.toString());

		// 2.제거 [가, 나, 다, 라, 마, 바, 사] 다, 마 제거한다.
		al.remove("다");
		al.remove("마");
		System.out.printf("al.remove(다),al.remove(마): %s \n", al.toString());

		// 3.추가 [가, 나, 라, 바, 사] "라"위치에 "차"추가
		al.add(2, "차");
		System.out.printf("al.add(2, 차): %s \n", al.toString());

		// 4.다른 리스트를 현재 리스트 추가
		// [가, 나, 차, 라, 바, 사] + [카, 타] => [가, 나, 차, 라, 바, 사, 카, 타]
		ArrayList<String> al2 = new ArrayList<String>();
		al2.add("카");
		al2.add("타");
		al.addAll(al2);
		System.out.printf("al.addAll(al2)+[카, 타]: %s \n", al.toString());

		// 5.다른 리스트를 현재 리스트 2번째 위치(나)에 추가
		// [가, 나, 차, 라, 바, 사, 카, 타] + [파, 하]
		// [가, 파, 하, 나, 차, 라, 바, 사, 카, 타]
		ArrayList<String> al3 = new ArrayList<String>();
		al3.add("파");
		al3.add("하");
		al.addAll(1, al3);
		System.out.printf("al.addAll(1, al3)+[파, 하]: %s \n", al.toString());

		// 6 변경 [가, 파, 하, 나, 차, 라, 바, 사, 카, 타] 2번째 파 -> 아 변경
		al.set(1, "아");
		System.out.printf("al.set(1,아): %s \n", al.toString());

		// 7. 삭제 [가, 아, 하, 나, 차, 라, 바, 사, 카, 타] 아 를삭제 index를 삭제
		// [가, 하, 나, 차, 라, 바, 사, 카, 타]
		al.remove(1);
		System.out.printf("al.remove(1): %s \n", al.toString());

		// 8. 삭제 [가, 하, 나, 차, 라, 바, 사, 카, 타] 카를 제거, Object를 삭제
		// [가, 하, 나, 차, 라, 바, 사, 타]
		al.remove("카");
		System.out.printf("al.remove(카): %s \n", al.toString());

		// 9. 모두삭제
		// [ ]
		al.clear();
		System.out.printf("al.clear(): %s \n", al.toString());

		// 10. 내용이 하나도 없나요?
		System.out.printf("al.isEmpty(): %b \n", al.isEmpty());

		// 11. 사이즈을 체크한다.
		System.out.printf("al.size(): %d \n", al.size());

		// 12. 가, 나, 다 추가하고, 내용을 반복문을 출력한다.
		al.add("가");
		al.add("나");
		al.add("다");
		for (int i = 0; i < al.size(); i++) {
			System.out.printf("%-4s", al.get(i));
		}
		System.out.println();

		// 13. 리스트를 배열로 만들고 배열내용을 출력한다.
		// [가, 나, 다]
		Object[] objArr = al.toArray();
		System.out.printf("Object[] objArr = al.toArray() : %s \n", Arrays.toString(objArr));

		// 14. 리스트를 배열로 만들고 배열내용을 출력한다. Object[] 받지않고 해당되는 String[] 받는다.
		String[] strArr = al.toArray(new String[0]);
		System.out.printf("String[] str = al.toArray(new String[0]) : %s \n", Arrays.toString(strArr));

		// 15. 리스트를 배열로 만들고 배열내용을 출력한다. Object[] 받지않고 해당되는 String[4] 받는다.
		String[] strArr2 = al.toArray(new String[4]);
		System.out.printf("String[] str = al.toArray(new String[4]) : %s \n", Arrays.toString(strArr2));

		// 16. 배열을 리스트로 변경한다. String[] strArr3 = new String[]{"다", "라", "바"} =>
		// list<String>
		// 조심(정적리스트): 삭제, 추가안됨, 수정됨
		String[] strArr3 = new String[] { "다", "라", "바" };
		List<String> al4 = Arrays.asList(strArr3);
		System.out.printf("List<String> al4 = Arrays.asList(strArr3) : %s \n", al4.toString());

		// 17 배열을 리스트로 변경한다. String[] strArr4 = new String[]{"다", "라", "바"} =>
		// list<String>
		// 조심(정적리스트): 삭제, 추가안됨, 수정됨 => 이 모든것을 다 되게 진행하고자 할때
		String[] strArr4 = new String[] { "다", "라", "바" };
		List<String> al5 = new ArrayList<String>(Arrays.asList(strArr4));
		System.out.printf("new ArrayList<String>(Arrays.asList(strArr4)) : %s \n", al5.toString());
		al5.add("사");
		al5.remove("다");
		System.out.printf("al5.add(사) al5.remove(다) : %s \n", al5.toString());

		// 18 List내용중에 원하는 객체가 있는지 체크하는 함수
		// contians(Object obj)
		// al5 [바, 라, 사]
		System.out.printf("al5[바, 라, 사] = al5.contains(바): %s \n", al5.contains("바"));
		System.out.printf("al5[바, 라, 사] = al5.contains(가): %s \n", al5.contains("가"));
	}
}
