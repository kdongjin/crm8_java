package chapter10.p08;

public class MainTest {

	public static void main(String[] args) {
		// Human 객체를 생성하고, 출력한다.
		Human human = new Human("홍길동", 40);
		human.setName("저길동");
		human.setAge(50);
		human.eat();
		human.sleep();
		System.out.printf("%s", human);

		// Student 객체생성 (부모 Human객체생성 자식인 Student객체 만든다)
		Student student = new Student(10, "저길동", 30);
		System.out.printf("%s", student);
		student.setStudentId(20);
		student.setName("수길동");
		student.setAge(40);
		student.eat();
		student.sleep();
		System.out.printf("%s", student);
		
		// Worker 객체생성(부모 Human객체생성,자식인 Worker객체 만든다)
		Worker worker = new Worker(10, "오길동", 50);
		System.out.printf("\n %s ", worker);
		worker.setWorkerId(100);
		worker.setName("워커");
		worker.setAge(30);
		worker.eat();
		worker.sleep();
		System.out.printf("\n %s ", worker);
	}

}
