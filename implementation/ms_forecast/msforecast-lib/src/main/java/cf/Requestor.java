package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Requestor implements Runnable {
	private InvocationData invocData;
	private InstanceInfo senderInfo;
	
	private final int MAX_RETRIES = 5;
	private final int TIMEOUTRETRY = 5000;
	private final int TIMEOUTLOOKUP = 10000;
	private DatagramSocket socket;
	
	private SenderRequestHandler sender;
	
	private boolean rightResponseRecieved = false;
	private LinkedList<String> myUID = new LinkedList<>();
	
	private Map<String, ResponseMessage> responseMap;
	
	private InstanceInfo reciever;
	
	private LinkedList<InstanceInfo> destinationInstances;
	private LinkedList<String> myCorrelationIDs = new LinkedList<>();
	
	private ExecutorService executor;
	
	
	
	public Requestor(InvocationData newInvoc,DatagramSocket socket,InstanceInfo senderInfo,LinkedList<InstanceInfo> destinationInstances) {
		this.invocData = newInvoc;
		this.socket = socket;
		this.senderInfo = senderInfo;
		this.destinationInstances = destinationInstances;
		this.executor = Executors.newFixedThreadPool(destinationInstances.size()); 
	}
	
	public void setServiceRegister(Map<String, ResponseMessage> responseMap) {
		this.responseMap = responseMap;
	}
	
	
	@Override
	public void run() {
		int currentTryCounter = 0;
		
		HashMap<String,RequestMessage> messagesSended = new HashMap<>();
		
		HashMap<String,ResponseMessage> messagesRecieved = new HashMap<>();
		
		messagesSended = makeMessageList();
		
		
		while(currentTryCounter < this.MAX_RETRIES && !checkResponseMapForResponses(messagesSended,messagesRecieved)) {
			++currentTryCounter;
			System.out.println("CURRENT TRY: " + currentTryCounter);
			for(RequestMessage request : messagesSended.values()) {
				if(!messagesRecieved.containsKey(request.getCorrelationID())) {
					executor.execute(new SenderRequestHandler(this.socket,createRequestDatagramPacket(request)));
				}
			}
			
		}
		
		if(checkResponseMapForResponses(messagesSended,messagesRecieved)) {
			this.invocData.getCallback().setResponses(messagesRecieved);
			this.invocData.getCallback().onSuccess();
		}
		
		else this.invocData.getCallback().onError();
		
		executor.shutdown();
		// System.out.println("Small Requestor stopped"); // MOMO HAT DIES UNCOMMENTED
	}
	
	
	private boolean checkResponseMapForResponses(HashMap<String,RequestMessage> messagesSended,HashMap<String,ResponseMessage> messagesRecieved) {
		boolean allResponsesRecieved = false;
		long startTime = System.currentTimeMillis();
		while(System.currentTimeMillis() - startTime < TIMEOUTRETRY) {
			for(RequestMessage request : messagesSended.values()) {
				ResponseMessage<?> response = this.responseMap.get(request.getCorrelationID());
				if(response != null) {
					messagesRecieved.put(response.getCorrelationID(), response);
					this.responseMap.remove(response.getCorrelationID());
				}
			}
			if(messagesSended.size() == messagesRecieved.size())
				return true;
		}
		return false;
}

	private HashMap<String,RequestMessage> makeMessageList() {
		HashMap<String,RequestMessage> messagesSended = new HashMap<>();
		for(InstanceInfo recieverInfo : this.destinationInstances) {
			String correlationID = UUIDGenerator.generateUUID();
			myCorrelationIDs.add(correlationID);
			RequestMessage request = new RequestMessage(this.senderInfo, recieverInfo, this.invocData.getRequest().getParameterObject());
			request.setCorrelationID(correlationID);
			request.setMethodName(this.invocData.getRequest().getMethodNameExchanged());
			request.setMethodName(this.invocData.getRequest().getMethodNameForecast());
			request.setMethodName(this.invocData.getRequest().getMethodNameProsumer());
			messagesSended.put(request.getCorrelationID(), request);
			createRequestDatagramPacket(request);
			this.executor.execute(new SenderRequestHandler(this.socket,createRequestDatagramPacket(request)));
		}
		return messagesSended;
	}

	private DatagramPacket createRequestDatagramPacket(RequestMessage request) {
		byte[] data = null;
		String ipString = request.getRecieverInfo().getIp();
		InetAddress ip = null;
		int portNumber = request.getRecieverInfo().getPort();
		
		try {
			data = Marshaller.marshallRequest(request);
			ip = InetAddress.getByName(ipString);
			// System.out.println(data); // MOMO HAT DIES UNCOMMENTED
		}catch(IOException e) {
			e.getStackTrace();
		}
		
//		System.out.println(data);
		DatagramPacket packet = new DatagramPacket(data,data.length,ip,portNumber);
		return packet;
	}
	
	public void setResponseMap(Map<String, ResponseMessage> responseMap) {
		this.responseMap = responseMap;
	}
	
	
}
