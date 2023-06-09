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
	private Map<String,InstanceInfo> serviceRegister;
	
	private InstanceInfo reciever;
	
	
	
	
	public Requestor(InvocationData data,DatagramSocket socket,InstanceInfo senderInfo,Map<String,InstanceInfo> register) {
		this.data = data;
		this.socket = socket;
		this.senderInfo = senderInfo;
		//this.sender = new SenderRequestHandler(data,socket);
		this.myUID = data.getUUID();
		this.serviceRegister = register;
	}
	
	public Requestor(InvocationData data,DatagramSocket socket,InstanceInfo senderInfo,Map<String,InstanceInfo> register,InstanceInfo reciever) {
		this.data = data;
		this.socket = socket;
		this.senderInfo = senderInfo;
		//this.sender = new SenderRequestHandler(data,socket);
		this.myUID = data.getUUID();
		this.serviceRegister = register;
		this.reciever = reciever;
	}
	
	@Override
	public void run() {
		
		int currentTryCounter = 0;
		String UUID = UUIDGenerator.generateUUID();
		this.data.setUUID(UUID);
		this.myUID = UUID;
		
		
		if(!this.data.isBroadcasting())
			this.reciever = this.checkRegisterForRecieverInfo();
		
		ResponseMessage<?> myResponse = null;
		
		if(this.reciever == null) { 
			this.data.getCallbackObject().setErrorCode(ErrorCode.NO_INSTANCES_FOUND);
			this.data.getCallbackObject().processResult();
			return;
		}
		DatagramPacket request = createRequestDatagramPacket();
		
			try {	
			int tries = 0;	
			while(!this.rightResponseRecieved && this.MAX_RETRIES > tries) {
				tries++;
				this.sender = new SenderRequestHandler(reciever.getPort(),reciever.getIp(),socket);
				sender.send(request);
				System.out.println(Thread.currentThread() + " has sent");
				long startTime = System.currentTimeMillis();
				 while (System.currentTimeMillis() - startTime < TIMEOUTRETRY) {
					 myResponse = responseMap.get(myUID);
				     if(myResponse == null) {
				    	 Thread.sleep(100);
				     }
				     else {
				    	 this.rightResponseRecieved = true;
				    	
				    	 if(!this.data.isBroadcasting())
				    		 this.doCallback(myResponse);
				    	 responseMap.remove(myUID);
				    	 return;
				        }
					 }
				}
			}catch(InterruptedException e) {
				e.getStackTrace();
			}
			if(myResponse == null) {
				this.data.getCallbackObject().setErrorCode(ErrorCode.NO_INSTANCES_FOUND);
				this.data.getCallbackObject().onError();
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
			if(this.serviceRegister.containsKey(this.data.getTargetInstanceID()))
				return this.serviceRegister.get(this.data.getTargetInstanceID());
		}
		return null;
	}
	
	
	
}
