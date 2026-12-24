package chapter18.p41;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.Socket;

public class ClientSocketMain {

	public static void main(String[] args) throws IOException {
		Socket socket = null; 
		BufferedInputStream bis = null; 
		System.out.printf("<<클라이언트>>\n");
		try {
			// 1.클라이언트 소켓(전화기)을 만든다 : 단1명만(127.0.0.1 : 10000)서버소켓 통화할수 전화기
			socket = new Socket("192.168.0.83", 10000);
			System.out.printf("상대방서버와접속성공\n");
			System.out.printf("서버주소:%s, 포트번호:%d\n",socket.getInetAddress(), socket.getPort());
			
			//2. 송수화기를 만든다.
			//수화기(네트워크속도차이때문에 : 버퍼링을 설치된 수화기)
			DataInputStream dis = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
			//송화기(네트워크속도차이때문에 : 버퍼링을 설치된 송화기)
		  DataOutputStream dos =  new DataOutputStream(new BufferedOutputStream(socket.getOutputStream())); 
		  
		  //3.파일을 전송
		  //1)전송할려고하는 파일객체
		  File file = new File("src/chapter18/p41/dog.jpg");
		  //2)해당되는파일을 inputStream(byte단위로 읽어오는것), reader:char단위로 읽어오는것
		  bis = new BufferedInputStream(new FileInputStream(file));
		  //3)서버에 파일이름을 전송
		  dos.writeUTF(file.getName());
		  dos.flush();
		  System.out.printf("서버에파일을전송했습니다.: %s \n", file.getName());
		  //4)서버에 파일내용을 전송 14만번 바이트를 전송 => [2048]
		  byte[] data = new byte[2048]; 
		  int length = 0; 
		  //파일정보를 한번에 [2048]바이트만큼 읽는다.
		  length = bis.read(data);
		  //length 가 -1이면 더이상 읽을 내용이 없다.
		  while (length != -1) {
				dos.writeInt(length);
				//[2048]에서 0번째위치부터 읽는 length길이까지만 보낸다.
				dos.write(data, 0, length);
				dos.flush();
				length = bis.read(data);
			}
		  //5)파일전체내용을 다 보냈으면 서버에 -1값을 전송한다.
		  dos.writeInt(-1);
		  dos.flush();
		  
		  //4.서버에서 파일전송완료를 읽는다.
		  String str = dis.readUTF();
		  System.out.printf("%s\n",str);
		  
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (socket != null) {
				socket.close();
			}
			if(bis != null) {
				bis.close();
			}
		}
		System.out.println("프로그램종료");
	}

}
