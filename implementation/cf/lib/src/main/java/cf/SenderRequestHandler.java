package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Optional;

public class SenderRequestHandler {
	
	private int port;
	private String ipAdress;
	private DatagramSocket socket;
	
	public SenderRequestHandler(int port, String ip, DatagramSocket socket) {
		this.port = port;
		this.ipAdress = ip;
		this.socket = socket;
	}
	
	public byte[] send(DatagramPacket request){
		byte[] buffer = new byte[1000];
		
		DatagramPacket response = new DatagramPacket(buffer,buffer.length);
		
		try {
			socket.send(request);
			System.out.println("Sender sendet packet!");
			
			socket.receive(response); //muss nicht seiner sein!
			
			System.out.println("Sender recieved packet!");
		} catch (IOException e) {
			e.printStackTrace();
		}	
		
		
		return response.getData();
	}
}
