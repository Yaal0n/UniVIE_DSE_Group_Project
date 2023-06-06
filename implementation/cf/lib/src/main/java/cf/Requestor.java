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
	private final int TIMEOUTRETRY = 5000;
	private final int TIMEOUTLOOKUP = 10000;
	private DatagramSocket socket;
	
	private SenderRequestHandler sender;
	
	private boolean rightResponseRecieved = false;
	private String myUID = null;
	
	private Map<String, ResponseMessage> responseMap;
	private Map<InstanceType,InstanceInfo> serviceRegister;
	
	private InstanceInfo reciever;
	
	public Requestor(InvocationData data,DatagramSocket socket,InstanceInfo senderInfo,Map<InstanceType,InstanceInfo> register) {
		this.data = data;
		this.socket = socket;
		this.senderInfo = senderInfo;
		//this.sender = new SenderRequestHandler(data,socket);
		this.myUID = data.getUUID();
		this.serviceRegister = register;
	}
	
	@Override
	public void run() {
		

		int currentTryCounter = 0;
		this.reciever = this.checkRegisterForRecieverInfo();
		
		ResponseMessage<?> myResponse = null;
		
		if(this.reciever == null) //EXCEPTION HANDLING!!!
			return;
		
		DatagramPacket request = createRequestDatagramPacket();
		
			try {	
			int tries = 0;	
			while(!this.rightResponseRecieved && this.MAX_RETRIES > tries) {
				tries++;
				
				this.sender = new SenderRequestHandler(reciever.getPort(),reciever.getIp(),socket);
				sender.send(request);
			
				long startTime = System.currentTimeMillis();
				 while (System.currentTimeMillis() - startTime < TIMEOUTRETRY) {//checking the Hashmap for korrekt response
					 myResponse = responseMap.get(myUID);
				     if(myResponse == null) {
				    	 Thread.sleep(100);
				       }
				     else {
				    	 this.rightResponseRecieved = true;
				    	 this.doCallback(myResponse);
				    	 responseMap.remove(myUID);
				    	 System.out.println(Thread.currentThread().getName() + " has recieved his package!");
				         break;
				        }
					 }
				}
			}catch(InterruptedException e) {
				e.getStackTrace();
			}
			System.out.println(Thread.currentThread().getName() + " is finished!");
	}
	
	private DatagramPacket createRequestDatagramPacket() {
		RequestMessage request = new RequestMessage(this.senderInfo,null,this.data.getParams());
		request.setUUID(myUID);
		
		byte[] data = null;
		InetAddress ip = null;
		int portNumber = this.reciever.getPort();
		
		try {
			data = Marshaller.marshall(request);
			ip = InetAddress.getByName(this.reciever.getIp());
		}catch(IOException e) {
			e.getStackTrace();
		}
		DatagramPacket packet = new DatagramPacket(data,data.length,ip,portNumber);
		return packet;
	}
	
	public void setResponseMap(Map<String, ResponseMessage> responseMap) {
		this.responseMap = responseMap;
	}
	
	private boolean isReponseMyResponse(ResponseMessage responseMessage) {
		return responseMessage.getUUID().equals(myUID);
	}
	
	private void doCallback(ResponseMessage myResponse) {
		 Callback callback = this.data.getCallbackObject();
    	 callback.setResult(myResponse.getResult());
    	 callback.processResult();
	}
	
	private InstanceInfo checkRegisterForRecieverInfo() {
		long startTime = System.currentTimeMillis();
		while (System.currentTimeMillis() - startTime < TIMEOUTLOOKUP) {
			if(this.serviceRegister.containsKey(this.data.getServiceType()))
				return this.serviceRegister.get(this.data.getServiceType());
		}
		return null;
	}
}
