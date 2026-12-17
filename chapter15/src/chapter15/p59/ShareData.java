package chapter15.p59;

public class ShareData {
	//빵접시 빵이 없음
	private boolean isEmpty = true;
	private int data; 
	public ShareData(int data) {
		this.data = data;
	}
	public synchronized void inputData(int data) throws InterruptedException {
		//빵접시에 빵이 있으면 당신은 대기하세요.
		if (!isEmpty) {
			//상대스레드가 나를깨우지 않으면 무한대로 대기
			wait();
		}
		//빵이없기때문에 빵을 만들어야됨.
		this.data = data; 
		System.out.printf("입력데이터:%d\n",data);
		this.isEmpty = false;
		//다른스레드가 wait() 상태를 깨운다.
		notifyAll();
	}
	public synchronized  void outputData() throws InterruptedException  {
		//빵접시에 빵이 없으면 당신은 대기하세요.
		if (isEmpty) {
			wait();
		}
		System.out.printf("출력데이터:%d\n",data);
		this.data = 0;
		this.isEmpty = true;
		notifyAll(); 
	}
}
