package chapter18.p37;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class ClientSocketMain {

	public static void main(String[] args) throws IOException {
		Socket socket = null; 
		System.out.printf("<<클라이언트>>\n");
		try {
			// 1.클라이언트 소켓(전화기)을 만든다 : 단1명만(127.0.0.1 : 10000)서버소켓 통화할수 전화기
			socket = new Socket("192.168.0.87", 10000);
			System.out.printf("상대방서버와접속성공\n");
			System.out.printf("서버주소:%s, 포트번호:%d\n",socket.getInetAddress(), socket.getPort());
			
			//2. 송수화기를 만든다.
			//수화기(네트워크속도차이때문에 : 버퍼링을 설치된 수화기)
			DataInputStream dis = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
			//송화기(네트워크속도차이때문에 : 버퍼링을 설치된 송화기)
		  DataOutputStream dos =  new DataOutputStream(new BufferedOutputStream(socket.getOutputStream())); 
		  
		  //3. 대화를 나누는 프로토콜(1.송신자:안녕하세요, 2.수신자: 받음, 3.수신자:어서오세요, 4.송신자:받음 
		  //1.송신자:안녕하세요. System.out.println() : 1024바이트 모여서 한번에 간다. 
		  dos.writeUTF("꾸벅^ 꾸벅^");
		  dos.flush(); //바로보내는기능
		  //4.송신자:받음 readUTF() :함수는 읽을때까지 무한 대기
		  String message = dis.readUTF();
		  
		  System.out.printf("서버보낸메세지: %s\n",message);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (socket != null) {
				socket.close();
			}
		}
		

	}

}
