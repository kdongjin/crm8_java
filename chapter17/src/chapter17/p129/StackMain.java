package chapter17.p129;

import java.util.Stack;
import java.util.Vector;

public class StackMain {

	public static void main(String[] args) {
		// Stack collection framework 
		Stack<Student> stack = new Stack<Student>();
		
		//1.객체추가 push(E)
		stack.push(new Student(1,"홍길동"));
		stack.push(new Student(2,"저길동"));
		stack.push(new Student(3,"구길동"));
		stack.push(new Student(4,"마길동"));
		System.out.printf("Stack<Student> stack: %s \n",stack.toString());

		//2.객체를 최상위것을 본다. peek()
		System.out.printf("stack.peek(): %s \n",stack.peek());
		System.out.printf("stack.size(): %s \n",stack.size());
		
		//3.검색 위치 = search(Object)
		System.out.printf("stack.search(new Student(2,저길동)): %d \n",stack.search(new Student(2,"저길동")));
		System.out.printf("stack.search(new Student(4,마길동)): %d \n",stack.search(new Student(4,"마길동")));
		System.out.printf("stack.search(new Student(5,마길동)): %d \n",stack.search(new Student(5,"마길동")));
		
		//4. 제일위에 있는것은 뽑아버림. pop()
		System.out.printf("stack.pop(): %s \n",stack.pop());
		System.out.printf("stack.size(): %s \n",stack.size());
		System.out.printf("Stack<Student> stack: %s \n",stack.toString());
		
		//5.스택에 객체가 있는지 체크 empty()
		System.out.printf("stack.empty(): %s \n",stack.empty());
	}
}









