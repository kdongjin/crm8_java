package exampleTest.chapter06;

import java.util.Objects;

public class Product implements Comparable<Product> {
	// 인멤: 상품번호, 상품명, 브랜드, 가격
	private int productNo;
	private String productName;
	private String brand;
	private int price;

	// 디생,매생,this통합
	public Product() {
		this(0, null, null, 0); 
	}
	public Product(int productNo, String productName, String brand, int price) {
		super();
		this.productNo = productNo;
		this.productName = productName;
		this.brand = brand;
		this.price = price;
	}


	// 겟터,셋터,오버라이딩(equals,hashcode,toString)),information
	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public int getProductNo() {
		return productNo;
	}

	public void setProductNo(int productNo) {
		this.productNo = productNo;
	}

	@Override
	public int hashCode() {
		return Objects.hash(productNo);
	}

	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Product)) {
			return false;
		}
		Product product = (Product) obj;
		return this.productNo == product.productNo;
	}

	@Override
	public String toString() {
		return "Product [price=" + price + ", brand=" + brand + ", productName=" + productName + ", productNo=" + productNo
		    + "]";
	}

	public void information() {
		System.out.printf("%s\n",this.toString());
	}

	// public int compareTo(Product product)
	// 문자열비교는 compareTo 비교하면 된다. 
	@Override
	public int compareTo(Product product) {
		// 0, 양수, 음수
		return this.productName.compareTo(product.productName);
	}
}














