package exampleTest.chapter09.view;

import java.util.List;
import java.util.Scanner;

import exampleTest.chapter09.controller.MusicController;
import exampleTest.chapter09.model.Music;

public class MusicView {
	private MusicController mc;
	private Scanner scan; 
	
	public MusicView() {
		mc = new MusicController();
		scan = new Scanner(System.in); 
	}
	
	public void musicMenu() {
		boolean exitFlag = false; 
		while (!exitFlag) {
			System.out.printf("1.마지막위치에서곡추가\n2.첫위치에서곡추가\n3.전체곡목록출력\n4.특정곡검색\n"
					+ "5.특정곡삭제\n6.특정곡수정\n7.곡명오름차순정렬\n8.가수명내림차순정렬\n9.종료\n>>");
			int no = Integer.parseInt(scan.nextLine());
	
			switch (no) {
			case 1:
				insertLastMusic(); 
				break;
			case 2:
				insertFirstMusic();
				break;
			case 3:
				System.out.printf("3.전체곡목록출력=== \n");
				printAllMusic(); 
				break;
			case 4:
				System.out.printf("4.특정곡검색=== \n");
				findTitleMusic(); 
				break;
			case 5:
				System.out.printf("5.특정곡삭제=== \n");
				deleteTitleMusic(); 
				break;
			case 6:
				System.out.printf("6.특정곡수정=== \n");
				modifyTitleMusic(); 
				break;
			case 7:
				System.out.printf("7.곡명오름차순정렬=== \n");
				ascendingTitleMusic();
				break;
			case 8:
				System.out.printf("8.가수명내림차순정렬=== \n");
				desendingSingerMusic(); 
				break;
			case 9:
				exitFlag = true;
				if(scan != null) {
					scan.close();
				}
				break;
			default:
				System.out.printf("올바른번호를 선택해주세요.  \n");
				break;
			}
		}
	}


	//1.마지막위치에서곡추가(노래제목,가수입력)
	private void insertLastMusic() {
		System.out.print("titile:");
		String title = scan.nextLine();
		System.out.print("singer:");
		String singer = scan.nextLine();
		mc.insertLastMusic(title, singer);
	}
	//2.첫위치에서곡추가
	private void insertFirstMusic() {
		System.out.print("titile:");
		String title = scan.nextLine();
		System.out.print("singer:");
		String singer = scan.nextLine();
		mc.insertFirstMusic(title, singer);
	}
	//3.전체곡목록출력
	private void printAllMusic() {
		List<Music> ls = mc.getLs(); 
		for (Music music : ls) {
			System.out.println(music.toString());
		}
	}
	//4.특정곡검색
	private void findTitleMusic() {
		System.out.print("찾을노래제목>>");
		String title = scan.nextLine();
		List<Music> findMusicList = mc.findTitleMusic(title); 
		
		if(findMusicList == null) {
			System.out.println("곡을 잘못입력 했던지 또는 찿는곡이 없어요.");
			return; 
		}
		for (Music music : findMusicList) {
			System.out.println(music.toString());
		}
		
	}
	//5.특정곡삭제
	private void deleteTitleMusic() {
		System.out.print("삭제할노래제목>>");
		String title = scan.nextLine();
		String returnMessage = mc.deleteTitleMusic(title);
		System.out.println(returnMessage);
	}
	//6.특정곡수정
	private void modifyTitleMusic() {
		System.out.print("찾을노래제목>>");
		String title = scan.nextLine();
		System.out.print("수정할노래제목>>");
		String modifyTitle = scan.nextLine();
		String message = mc.modifyTitleMusic(title, modifyTitle);
		System.out.println(message);
	}
	//7.곡명오름차순정렬
	private void ascendingTitleMusic() {
		List<Music> ls = mc.ascendingTitleMusic();
		for (Music music : ls) {
			System.out.println(music.toString());
		}
	}
	//8.가수명내림차순정렬
	private void desendingSingerMusic() {
		List<Music> ls = mc.desendingSingerMusic();
		for (Music music : ls) {
			System.out.println(music.toString());
		}
	}

}



















