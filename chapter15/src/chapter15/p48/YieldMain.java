package chapter15.p48;

public class YieldMain {

	public static void main(String[] args)  {
		//같은클래스 두개 스레드를 생성한다.
		MyThread thread1 = new MyThread();
		thread1.setName("스레드1");
		thread1.setYieldFlag(false);
		thread1.setDaemon(true);

		MyThread thread2 = new MyThread();
		thread2.setName("스레드2");
		thread2.setYieldFlag(true);
		thread2.setDaemon(true);
		
		//두개스레드를 동시에 실행
		thread1.start();
		thread2.start();
		
		//메인스레드에서 두개스레드 1초씩 양보, 실행 번갈아가면서 실행
		for (int i = 0; i < 6; i++) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
			}
			thread1.setYieldFlag(!thread1.isYieldFlag());
			thread2.setYieldFlag(!thread2.isYieldFlag());
		}
		
		System.out.println("메인스레드 종료");
	}

}
