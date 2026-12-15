package chapter14.p32;

//값이 음수가 들어오면 예외를 발생시키는 클래스작성(Checked Exception)
public class MinusException extends Exception {
	public MinusException() {
		this(null); 
	}

	public MinusException(String Message) {
		super(Message);
	}
	
}
