package chapter15.p50;

public class ThreadSleepMain {

	public static void main(String[] args) throws InterruptedException {
		//1. 스레드객체를 생성한다.
		MyThread thread = new MyThread(); 
		thread.setName("나의스레드");
		//2. 스레드실행
		thread.start();
		//3. 메인스레드를 0.1초 동안 sleep 상태로설정
		// 메인스레드는 0.1초동안 time-waiting빠지다가 Runnable 상태로변경
		// myThrad 3초동안 time-waiting빠지중에 0.1 -> 2.9초남은상태
		Thread.sleep(100);
		System.out.printf("스레드이름 :%s 스레드상태: %s \n",
				thread.getName(), thread.getState());
		//4.메인스레드에서 2.9가 남은 time-waiting myThread를 인터럽트를 발생
		thread.interrupt();
		Thread.sleep(100);
		System.out.printf("스레드이름 :%s 스레드상태: %s \n",
				thread.getName(), thread.getState());
	}

}
