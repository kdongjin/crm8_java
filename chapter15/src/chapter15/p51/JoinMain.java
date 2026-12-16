package chapter15.p51;

public class JoinMain {

	public static void main(String[] args) throws InterruptedException {
		// 두개스레드를 생성하고 실행한다. 
		MyThread1 myThread1 = new MyThread1();
		myThread1.setName("스레드1");
		MyThread2 myThread2 = new MyThread2(myThread1);
		myThread2.setName("스레드2");
		//일정시간동안 자신의일을 실행
		myThread1.start(); 
		//myThread1이 작업하도록 3초동안 대기상태로 빠지고
		//3초 이후에 자신의 일을 실행한다.
		myThread2.start();
		//메인스레드 0.01 sleep 상태로 변경
		Thread.sleep(10);
		//두개의 스레드 상태값을 확인해서 출력
		System.out.printf("%s, %s \n"
				,myThread1.getName(),myThread1.getState());
		System.out.printf("%s, %s \n"
				,myThread2.getName(),myThread2.getState());
		//메인스레드가 myThread2 인터럽트설정
		myThread2.interrupt();
	  //메인스레드 0.01 sleep 상태로 변경
		Thread.sleep(10);
		//두개의 스레드 상태값을 확인해서 출력
		System.out.printf("%s, %s \n"
				,myThread1.getName(),myThread1.getState());
		System.out.printf("%s, %s \n"
				,myThread2.getName(),myThread2.getState());
	}

}




