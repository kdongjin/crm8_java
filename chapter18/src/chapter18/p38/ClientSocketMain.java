package chapter18.p38;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientSocketMain {

	public static void main(String[] args) throws IOException {
		Socket socket = null; 
		System.out.printf("<<클라이언트>>\n");
		try {
			// 1.클라이언트 소켓(전화기)을 만든다 : 단1명만(127.0.0.1 : 10000)서버소켓 통화할수 전화기
			socket = new Socket("192.168.0.83", 10000);
			System.out.printf("상대방서버와접속성공\n");
			System.out.printf("서버주소:%s, 포트번호:%d\n",socket.getInetAddress(), socket.getPort());
			
			//2. 송수화기를 만든다.
			//1)수화기생성
			BufferedReader dis = new BufferedReader(new InputStreamReader(socket.getInputStream(),"UTF-8"));
			//2)송화기, 키보드입력객체 생성 
		  PrintWriter dos =  new PrintWriter(socket.getOutputStream(),true); 
		  BufferedReader keybordIn = new BufferedReader(new InputStreamReader(System.in,"UTF-8"));
		  
		  //3.수신스레드지정(서버에서 받은메세지를 화면에 출력)
		  Thread receiver = new Thread( new Runnable() {
				@Override
				public void run() {
					try {
						String message = dis.readLine();
						while ( message != null) {
							System.out.printf("\n[서버상대방] %s \n",message);
							if ("exit".equalsIgnoreCase(message.trim())) {
								System.out.printf("상대방이 대화를 종료했습니다.\n");
								break; 
							}
							System.out.printf("[나]");
							message = dis.readLine();
						}
					} catch (IOException e) {
						System.out.printf("서버로부터 수신연결이 종료되었습니다.\n");
					}
				}
			}); 
		  //데몬스레드, 스레드작동
		  receiver.setDaemon(true);
		  receiver.start();
		  
		  //4.송신스레드지정(클라이언트가 화면에서 입력한글을 서버로 전송) : 메인스레드
		  //사용자가 키보드를 입력해서 엔터를 때릴때까지 기다리다가 입력하고 엔터를 때리면 상대방에게 전송
		  //사용자가 exit 를 입력하면 무란루프를 끝낸다.
			System.out.printf("[나]");
		  String sendMessage = keybordIn.readLine();
		  while (sendMessage != null) {
				dos.printf("%s\n",sendMessage);
				if ("exit".equalsIgnoreCase(sendMessage)) {
					System.out.printf("대화를 종료합니다.\n");
					break; 
				}
				System.out.printf("[나]");
				sendMessage = keybordIn.readLine();
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (socket != null) {
				socket.close();
			}
		}
		
		System.out.println("프로그램종료");

	}

}
