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
	private Map<String,InstanceInfo> serviceRegister;
	private DatagramSocket socket;
	private boolean isClosed = false; 
	
	public ResponseKeeper(Map<String, ResponseMessage> map , DatagramSocket socket,Map<String,InstanceInfo> register) {
		this.responseMap = map;
		this.socket = socket;
		this.serviceRegister = register;
	}

	@Override
	public void run() {
		while(!this.isClosed()) {
			byte[] buffer = new byte[5000];
			DatagramPacket response = new DatagramPacket(buffer,buffer.length);
			try {
				socket.receive(response);
				ResponseMessage<?> responseMessage = (ResponseMessage<?>) Marshaller.unmarshallResponse(response.getData());
				 
				if(responseMessage.getDiscoveryStatus() == DiscoveryStatus.DISCOVERY) {
					InstanceInfo recieverInfo = responseMessage.getReciever();
					this.serviceRegister.put(recieverInfo.getInstanceID(), recieverInfo);
				}
				else this.responseMap.put(responseMessage.getCorrelationID(), responseMessage);
				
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
