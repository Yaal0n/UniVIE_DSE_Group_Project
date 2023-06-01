package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

//TESTING for only one Socket.
public class ResponseKeeper implements Runnable{
	private Map<String, ResponseMessage> responseMap;
	private Map<InstanceType,InstanceInfo> serviceRegister;
	private DatagramSocket socket;
	private boolean isClosed = false; 
	
	public ResponseKeeper(Map<String, ResponseMessage> map , DatagramSocket socket,Map<InstanceType,InstanceInfo> register) {
		this.responseMap = map;
		this.socket = socket;
		this.serviceRegister = register;
	}

	@Override
	public void run() {
		while(!this.isClosed()) {
			byte[] buffer = new byte[1000];
			DatagramPacket response = new DatagramPacket(buffer,buffer.length);
			try {
				System.out.println("ResponseKeeper is waiting!");
				socket.receive(response);
				System.out.println("ResponseKeeper got a Packet!");
				ResponseMessage<?> responseMessage = (ResponseMessage<?>) Marshaller.unmarshall(response.getData());
				
				if(responseMessage.getDiscoveryType() == DiscoveryStatus.DISCOVERY) {
					InstanceInfo recieverInfo = responseMessage.getReceiver();
					this.serviceRegister.put(recieverInfo.getType(), recieverInfo);
					System.out.println("keeper bekam das Discovery Packet!");
				}
				else this.responseMap.put(responseMessage.getUUID(), responseMessage);
				
			}catch (IOException | ClassNotFoundException e) {
				if(isClosed)
					System.out.println("ResponseKeeper finished!");
			}
		}
		System.out.println("Map Size: " + this.responseMap.size());
	}
	
	public synchronized void close() {
		this.isClosed = true;
		this.socket.close();
	}
	
	private synchronized boolean isClosed() {
		return this.isClosed;
	}
	
	
	
	
}
