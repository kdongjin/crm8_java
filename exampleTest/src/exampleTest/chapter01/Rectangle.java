package exampleTest.chapter01;

public class Rectangle {
	//멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private double width;
	private double height;
	//생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public Rectangle() {
		this(0.0, 0.0);
	}
	public Rectangle(double width, double height) {
		super();
		this.width = width;
		this.height = height;
	}
	//멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	//이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	public double getWidth() {
		return width;
	}
	public void setWidth(double width) {
		this.width = width;
	}
	public double getHeight() {
		return height;
	}
	public void setHeight(double height) {
		this.height = height;
	}
	public double calArea() {
		return width * height;
	}
	
	public double perimeter() {
		return (width + height) * 2; 
	}
	@Override
	public String toString() {
		String strData = String.format("area = %.2f, perimeter = %.2f", calArea(), perimeter());
		return "Rectangle [width=" + width + ", height=" + height +", " + strData +"]";
	}
	
}










