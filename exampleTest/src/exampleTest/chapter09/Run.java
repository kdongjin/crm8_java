package exampleTest.chapter09;

import exampleTest.chapter09.view.MusicView;

public class Run {

	public static void main(String[] args) {
		// 음악단위프로젝트 실행
		MusicView mv = new MusicView(); 
		mv.musicMenu();
		
		System.out.println("프로그램 종료");
	}

}
