package chapter15.p32;

//공유데이터 클래스
public class ShareData {
	//멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	public int data = 3; 
	//생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public ShareData() {
		this(3);
	}
	public ShareData(int data) {
		super();
		this.data = data;
	}
	//멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public void plusData() {
		synchronized (this) {
			int tempData = this.data;
			//cpu 시간할당변경할 수 있도록 고의시간지연
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			  this.data = tempData + 1;
		}
	}
	//이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	//이너인터페이스(정적 이너인터페이스)
}
