package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.Optional;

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
			
			try {
				RequestMessage testing = (RequestMessage) Marshaller.unmarshallRequest(this.packet.getData());
			} catch (ClassNotFoundException | IOException e) {
				e.printStackTrace();
			}
			socket.send(packet);
			System.out.println(Thread.currentThread().getName() + " sendet a packet!");
		} catch (IOException e) {
			System.out.println("Socket got Closed!!!");
		}
	}
	
}
