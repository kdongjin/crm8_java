package chapter10.p08;

//부모:Human
public class Student extends Human {
	//멤버변수(인메1,정멤),부모(인메2) : 3개
	int studentId;
	//생성자(디생,매생: 오버로딩-this통합), 부모
	//1. 자식은 반드시 부모생성자를 책임을 져야한다.(부모매개변수가 많은것을선택) 
	public Student() {
		this(0, null, 0);
	}
	public Student(int studentId,String name, int age) {
		super(name, age);
		this.studentId = studentId;
	}
	//멤버함수(인멤함,정멤함: getter, setter, cal, print)
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	@Override
	public String toString() {
		String strData = String.format("name = %s, age = %d ", this.getName(), this.getAge());
		return "Student [studentId=" + studentId +","+strData+ "]";
	}
	
}
