package chapter14.p32;

//점수가 100초과를 하면 예외를 발생시키는 클래스
public class OverException extends Exception{
	public OverException() {
		this(null);
	}
	public OverException(String message) {
		super(message);
	}
}
