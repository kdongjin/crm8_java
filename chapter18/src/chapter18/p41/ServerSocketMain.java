package chapter18.p41;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerSocketMain {

	public static void main(String[] args) throws IOException {
		ServerSocket serverSocket = null; 
		Socket socket = null; 
		BufferedOutputStream bos = null; 
		System.out.printf("<<서버>>\n");
		try {
			//1.서버소켓(전화기)을 만든다 : 누구든지 서버가 허용한 10000 요청한 클라이언트와 대화가능한 전화기
			serverSocket = new ServerSocket(10000);
			
			//2.클라이언트전용서버소켓을 생성한다. accept(): 대화를 접속할때 무한대기,접속요청이 수락이되면 소켓(전화기)생성 
			socket = serverSocket.accept();
			System.out.printf("클라이언트 연결수락\n");
			System.out.printf("클라이언트주소:%s, 포트번호:%d\n",socket.getInetAddress(), socket.getPort());
			
			//3. 클라이언트전용서버소켓 송수화기를 만든다.
			//수화기(네트워크속도차이때문에 : 버퍼링을 설치된 수화기)
			DataInputStream dis = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
			//송화기(네트워크속도차이때문에 : 버퍼링을 설치된 송화기)
		  DataOutputStream dos =  new DataOutputStream(new BufferedOutputStream(socket.getOutputStream())); 
		  
		  //4-1. 파일명을 읽는다.
		  String receiveFileName = dis.readUTF();
		  System.out.printf("클라이언트로부터 파일명수신: %s \n",receiveFileName);
		  
		  //4-2. 서버에 받은파일명으로 파일을 생성하고, 파일내용을 저장할 수 있도록 
		  File file = new File("src/chapter18/p41/file_server/"+receiveFileName);
		  //4-3 해당되는파일을 outputStream(byte단위로 저장), writer:char단위로 저장
		  bos = new BufferedOutputStream(new FileOutputStream(file));
		  
		  //5.읽어온데이터를 파일에 저장한다. 
		  byte[] data = new byte[2048];
		  int length = dis.readInt();
		  while (length != -1) {
		  	//데이터를 사이즈만큼 읽는다.
				dis.read(data, 0, length);
				//데이터를 사이즈만큼 저장한다.
				bos.write(data, 0, length);
				bos.flush();
				length = dis.readInt();
			}
		  
		  System.out.printf("클라이언트받은 파일수신완료");
		  //6. 클라이언트에게 파일전송완료 보낸다.
		  dos.writeUTF("파일전송완료");
		  dos.flush();
		  
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (serverSocket != null) {
				serverSocket.close();
			}
			if (socket != null) {
				socket.close();
			}
			if(bos != null) {
				bos.close();
			}
		}
		
		System.out.println("서버프로그램 종료");
	}

}
