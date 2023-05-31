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
	
	public SenderRequestHandler(int port, String ip, DatagramSocket socket) {
		this.port = port;
		this.ipAdress = ip;
		//this.socket = socket;
		try {//unsicher
			this.socket = new DatagramSocket();
		} catch (SocketException e) {
			e.printStackTrace();
		}
	}
	
	public byte[] send(DatagramPacket request){
		byte[] buffer = new byte[1000];
		
		DatagramPacket response = new DatagramPacket(buffer,buffer.length);
		
		try {
			socket.send(request);
			System.out.println("Sender sendet packet!");
			socket.setSoTimeout(5000);
			
			socket.receive(response); //muss nicht seiner sein!
			System.out.println("Sender recieved packet!");
			
		} catch (IOException e) {
			System.out.println("No package recieved!");
			ResponseMessage<String> errorResponse = this.createErrorResponseMessage();
			try {
				this.socket.close();
				return Marshaller.marshall(errorResponse);
			} catch (IOException e1) {
				e1.printStackTrace();
			}
		}
		this.socket.close();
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
