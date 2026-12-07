package chap06.p05;

public class Car {
	//멤버변수
	String color;
	String type; 
	String name;
	int no;
	boolean obstacleFlag;
	
	//멤버함수. getter, setter, 계산함수
	
	//멤버함수(운전)
	public void drive() {
		//만약에 운전자의 이름이 없다면 종료한다. 
		if (name == null || name.equals("") || no < 10000000 || no > 99999999) {
			System.out.printf("사용자의 이름이 등록이 안되었습니다. 고객님");
			return; 
		}
		//모든 데이터가 잘 들어 왔다면 
		System.out.printf("%8d번호를 가지고 있는 %s님이 %s %s엔진을 운전하고 있습니다.\n",no,name, color, type);
	}

  //멤버함수(정지)
	public void stop() {
		//만약에 운전자의 이름이 없다면 종료한다. 
		if (name == null || name.equals("") || no < 10000000 || no > 99999999) {
			System.out.printf("사용자의 이름이 등록이 안되었습니다. 고객님");
			return; 
		}
		//모든 데이터가 잘 들어 왔다면 
		System.out.printf("%8d번호를 가지고 있는 %s님이 %s %s엔진을 정지하였습니다.\n",no,name, color, type);
	}


	
	//setter, getter 함수
	public String getColor() {
		return color;
	}
	

	public void setColor(String color) {
		this.color = color;
	}

	public String getType() {
		return this.type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getNo() {
		return this.no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public boolean isObstacleFlag() {
		return obstacleFlag;
	}

	public void setObstacleFlag(boolean obstacleFlag) {
		this.obstacleFlag = obstacleFlag;
	}
}








