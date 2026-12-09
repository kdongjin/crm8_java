package chapter10.p08;

public class Worker extends Human {
	private int workerId;

	public Worker() {
		this(0, null, 0);
	}

//자식은 부모 생성자를 책임을 져야한다.
	public Worker(int workerId, String name, int age) {
		super(name, age);
		this.workerId = workerId;
	}

	public int getWorkerId() {
		return workerId;
	}

	public void setWorkerId(int workerId) {
		this.workerId = workerId;
	}

	@Override
	public String toString() {
		String strData = String.format("name = %s, age = %d", this.getName(), this.getAge());
		return "Worker [workerId=" + workerId + ", " + strData + "]";
	}

}