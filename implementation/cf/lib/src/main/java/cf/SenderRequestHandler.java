package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.Optional;

public class SenderRequestHandler {
	
	private int port;
	private String ipAdress;
	private DatagramSocket socket;
	private InstanceInfo senderInfo;
	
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
			System.out.println(Thread.currentThread().getName() + " sendet a packet!");
			
		} catch (IOException e) {
			System.out.println("Socket got Closed!!!");
		}
		return response.getData();
	}

	private ResponseMessage<String> createErrorResponseMessage() {
		ResponseMessage<String> response = new ResponseMessage<String>(null,null);
		response.setErrorCode(ErrorCode.ERROR);
		response.setResult("Not Avalaible");
		response.setUUID("999");
		return response;
	}
	
}
