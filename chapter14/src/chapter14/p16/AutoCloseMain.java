package chapter14.p16;

public class AutoCloseMain {

	public static void main(String[] args) {
		// 자원해제
		A a = null; 
		try {
			a = new A("특정파일");
			System.out.printf("%s",a.toString());
			a.printResource();
		} catch (Exception e) {
			System.out.println("예외가 발생했음");
		} finally {
			if (a.getResource() != null) {
				try {
					a.close();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}

	}

}
