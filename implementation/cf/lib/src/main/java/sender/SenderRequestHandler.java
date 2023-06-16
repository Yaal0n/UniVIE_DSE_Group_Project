package sender;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;


public class SenderRequestHandler implements Runnable{
	private DatagramSocket socket;
	private DatagramPacket packet;
	
	public SenderRequestHandler(DatagramSocket socket, DatagramPacket packet) {
		this.socket = socket;
		this.packet = packet;
	}
	
	
	@Override
	public void run(){
		try {
			socket.send(packet);
		} catch (IOException e) {
			System.out.println("Socket got Closed!!!");
		}
	}
	
	
	
}
