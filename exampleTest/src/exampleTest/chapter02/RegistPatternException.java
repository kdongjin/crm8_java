package exampleTest.chapter02;

public class RegistPatternException extends Exception{
	public RegistPatternException() {
		this("주민번호 예외발생"); 
	}

	public RegistPatternException(String message) {
		super(message);
	}
	
}
