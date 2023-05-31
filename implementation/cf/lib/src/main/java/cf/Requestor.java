package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Requestor implements Runnable {
	private InvocationData data;
	private InstanceInfo senderInfo;
	
	private final int MAX_RETRIES = 5;
	private final int TIMEOUT = 5000;
	
	private DatagramSocket socket;
	
	private SenderRequestHandler sender;
	
	private boolean rightResponseRecieved = false;
	private String myUID = null;
	
	private Map<String, ResponseMessage> responseMap;
	
	
	
	public Requestor(InvocationData data,DatagramSocket socket,InstanceInfo senderInfo) {
		this.data = data;
		this.socket = socket;
		this.senderInfo = senderInfo;
		this.sender = new SenderRequestHandler(data.getPort(),data.getIpAdress(),socket);
		this.myUID = data.getUUID();
	}
	
	@Override
	public void run() {
		int currentTryCounter = 0;
		DatagramPacket request = createRequestDatagramPacket();
		ResponseMessage myResponse = null;
			try {
				
			int tries = 0;	
			while(!this.rightResponseRecieved && this.MAX_RETRIES > tries) {
				tries++;
				
				this.sender = new SenderRequestHandler(data.getPort(),data.getIpAdress(),socket);
				byte[] newResponseByte = sender.send(request);
				ResponseMessage responseMessage = (ResponseMessage) Marshaller.unmarshall(newResponseByte);
				
				if(this.isReponseMyResponse(responseMessage)) {
					myResponse = responseMessage;
					this.rightResponseRecieved = true;
					break;
				}else {
					if(responseMessage.getErrorCode() != ErrorCode.ERROR) {
						synchronized(responseMap) {
							responseMap.put(responseMessage.getUUID(), responseMessage);
						}
					}
					long startTime = System.currentTimeMillis();
			        long timeout = 5000; 
			        
					 while (System.currentTimeMillis() - startTime < timeout) {
				        	synchronized(responseMap) {
				        		myResponse = responseMap.get(myUID);
				        	}
				        	if(myResponse == null) {
				        		Thread.sleep(100);
				        	}
				        	else {
				        		this.rightResponseRecieved = true;
				        		synchronized(responseMap) {
				        			responseMap.remove(myUID);
				        		}
				        		break;
				        	}
					 }
				}
			}
			}catch(IOException | InterruptedException | ClassNotFoundException e) {
				e.getStackTrace();
			}
	}
	
	private DatagramPacket createRequestDatagramPacket() {
		RequestMessage request = new RequestMessage(null,null,this.data.getParams());
		request.setUUID(myUID);
		
		byte[] data = null;
		InetAddress ip = null;
		int portNumber = this.data.getPort();
		
		try {
			data = Marshaller.marshall(request);
			ip = InetAddress.getByName(this.data.getIpAdress());
			}catch(IOException e) {
				e.getStackTrace();
		}
		DatagramPacket packet = new DatagramPacket(data,data.length,ip,portNumber);
		return packet;
	}
	
	public void setResponseMap( Map<String, ResponseMessage> responseMap) {
		this.responseMap = responseMap;
	}
	
	private boolean isReponseMyResponse(ResponseMessage responseMessage) {
		return responseMessage.getUUID().equals(myUID);
	}
	
	
	
	
	
}
