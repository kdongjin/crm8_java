package chapter17.p47;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class TreeSet2Main {

	public static void main(String[] args) {
		// 1. 삽입 Set 생성 추가 : 가, 나, 다, 라, 마, 바, 사, 다
		Set<Student> al = new TreeSet<Student>();
		al.add(new Student(1, "가"));
		al.add(new Student(2, "나"));
		al.add(new Student(3, "다"));
		al.add(new Student(4, "라"));
		System.out.printf("TreeSet<Student>():\n%s\n", al.toString());

		// 2.제거 [Student [no=1, name=가], Student [no=2, name=나], Student [no=3, name=다],
		// Student [no=4, name=라]]
		// Student [no=2, name=나]제거한다.
		al.remove(new Student(2, "나"));
		System.out.printf("al.remove(new Student(2,나)):\n%s\n", al.toString());

		// 3.추가 [Student [no=1, name=가], Student [no=3, name=다], Student [no=4, name=라]]
		// al.add(2, "차");
		al.add(new Student(2, "나"));
		al.add(new Student(5, "라"));
		al.add(new Student(0, "가"));
		System.out.printf("al.add(new Student(2,나)),al.add(new Student(5,라)),	al.add(new Student(0, 가)):\n%s \n",
		    al.toString());

		// 4.다른 리스트를 현재 리스트 추가
		// [[0, 가], [1, 가], [2, 나], [3, 다], [4, 라], [5, 라]] + [[6,카],[7,타]]
		Set<Student> al2 = new TreeSet<Student>();
		al2.add(new Student(6, "카"));
		al2.add(new Student(7, "타"));
		al.addAll(al2);
		System.out.printf("al.addAll(al2)+[[6,카],[7,타]]:\n%s \n", al.toString());

	  //5. 모두삭제 
		al.clear(); 
		System.out.printf("al.clear(): %s \n",al.toString()); 
		  
	  //6. 내용이 하나도 없나요? 
		System.out.printf("al.isEmpty(): %b \n", al.isEmpty());
		  
		//7. 사이즈을 체크한다. 
		System.out.printf("al.size(): %d \n", al.size());

		
	  //8. 향상된 for문을 활용해서 가져온다.
		al.add(new Student(1, "가"));
		al.add(new Student(2, "나"));
		al.add(new Student(3, "다"));
		al.add(new Student(4, "라"));
	  for (Student student : al) {
	  	System.out.printf("%s", student.toString()); 
	  }
		System.out.println();
		  
		  
		  // 9. 가, 나, 다 추가하고, 내용을 반복문을 출력한다. // set 인덱스가 없기 때문에 반복문을 통해서 가져올 방법이 없다.
		  // 향상된 for문을 활용해서 가져온다. => for each문 // 향상된 for문이 등장하기 전에 사용했던 방법 //
		  //iterator(), hasNext(), next() Set<String> set = new LinkedHashSet<String>();
		  Iterator<Student> iterator = al.iterator();
		  //2) 반복문 활용해서 출력한다. 
		  while(iterator.hasNext() == true) { 
		  	Student student = (Student)iterator.next();
		    System.out.printf("%s", student); 
		   }
		  System.out.println();
		  
		  
		  
		  // 10. TreeSet를 배열로 만들고 배열내용을 출력한다.
		  //[[1, 가], [2, 나], [3, 다], [4, 라]] 
		  Object[] objArr = al.toArray(); 
		  System.out.printf("Object[] objArr = al.toArray() :\n%s \n",Arrays.toString(objArr));
		  
		  // 11. TreeSet를 배열로 만들고 배열내용을 출력한다. Student[] 받는다.
		  Student[] stuArr = al.toArray(new Student[0]);
		  System.out.printf("Student[] stuArr = al.toArray(new Student[0]) :\n%s \n",
		  Arrays.toString(stuArr));
		  //Student[] stuArr : 배열[[1, 가], [2, 나], [3, 다], [4, 라]]
		  //1)create, 2)update, 3)read, 4)delete, 5)select
		  //1)create (안됨)
		  System.out.printf("stuArr.length=%d\n",stuArr.length);
		  //java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
		  //stuArr[4] = new Student(5,"마");
		  
		  //2)update [2, 나] => [2,바] 변경
		  stuArr[1].setName("바");
		  System.out.printf("배열출력 : %s \n",Arrays.toString(stuArr));
		  
		  //3)read 전체를 하나씩 하나씩 읽어주세요. 반복문, 향상된 반복문
		  for (Student student : stuArr) {
		  	System.out.printf("%s",student.toString());
			}
		  System.out.println();
		  for (int i = 0; i < stuArr.length; i++) {
		  	System.out.printf("%s",stuArr[i].toString());
			}
		  System.out.println();
		  //4)delete 삭제는 안되지만, 그 해당된 위치에 null 입력하면 삭제기능을 표현할수 있다. 
		  //[2, 나] 삭제
		  stuArr[1] = null; 
		  for (Student student : stuArr) {
		  	if (student == null) {
		  		System.out.printf("[null]");
				}else {
					System.out.printf("%s",student.toString());
				}
			}
		  System.out.println();
		  //5)select : stuArr[0 ~ 3]
		  
		  // 12. 리스트를 배열로 만들고 배열내용을 출력한다. Object[] 받지않고 해당되는 Student[4] 받는다. 
		  //[[1, 가], [2, 바], [3, 다], [4, 라], null]
		  Student[] stuArr2 = al.toArray(new Student[5]);
		  System.out.printf("Student[] stuArr2 = al.toArray(new Student[4]) :\n%s \n",
		  Arrays.toString(stuArr2));
		  
		  
		  // 13 배열을 TreeSet변경한다. 주의: 배열속에 null값이 있으면 TreeSet변경하면 오류가 발생한다.
		  //Student[] stuArr2 : [[1, 가], [2, 바], [3, 다], [4, 라], null] 
      //Set<Student> al6 = new TreeSet<Student>(Arrays.asList(stuArr2));
      Set<Student> al6 = new TreeSet<Student>(); 
      for (Student student : stuArr2) {
				if (student == null) {
					continue; 
				}
				al6.add(student); 
			}
		  System.out.printf("new TreeSet<Student>(Arrays.asList(stuArr2)):\n%s\n", al6.toString());
		  al6.add(new Student(5,"사")); 
		  al6.remove(new Student(4,"라")); 
		  System.out.printf("al6.add(new Student(5,사)) al6.remove(new Student(4,라)):\n%s\n", al6.toString());

		  // 14 Set내용중에 원하는 객체가 있는지 체크하는 함수 // contians(Object obj) 
		  // al6[[1, 가], [2, 바], [3, 다], [5, 사]]
		  System.out.printf("al6[[1, 가], [2, 바], [3, 다], [5, 사]] = al6.contains([2,바]): %s \n",
		  al6.contains(new Student(2,"바")));
		  System.out.printf("al6[[1, 가], [2, 바], [3, 다], [5, 사]] = al6.contains([6,자]): %s \n",
  		al6.contains(new Student(6,"자")));
	}
}
