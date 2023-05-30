package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RequestorCoordinator implements Runnable{
	private HashMap<String, InstanceInfo> register = null;
	private String senderId = null;
	private ExecutorService executor = Executors.newFixedThreadPool(10); 
	
	private int portNumber;
	private String ipAdress;
	private DatagramSocket socket;
	
	private boolean isClosed;
	
	private Queue<InvocationData> toDo;
	
	
	private Map<String, ResponseMessage> responseMap = Collections.synchronizedMap(new HashMap<>());
	//private Map<String, PollObject> pollObjectMap = Collections.synchronizedMap(new HashMap<>());
	//EQUALS
	
	private InstanceInfo senderInfos;
	
	
	public RequestorCoordinator(HashMap<String, InstanceInfo> register,int port, String ip) {
		this.register = register;
		this.portNumber = port;

		this.ipAdress = ip;
		this.isClosed = false;
		this.toDo = new LinkedList<InvocationData>();
		
		try {
			this.socket = new DatagramSocket();
		} catch (SocketException e) {
			e.printStackTrace();
		}
		
		this.senderInfos = new InstanceInfo(InstanceType.MSForecast,this.portNumber,this.ipAdress,"12313");
	}
	
	
	public synchronized void submitTask(InvocationData invocation) {
		toDo.add(invocation);
	}
	
	
	@Override
	public void run() {
		while(!isClosed()) {
			if(!this.toDo.isEmpty()) {
				InvocationData currentInvoc = toDo.poll();
				String uuid = UUIDGenerator.generateUUID(responseMap);
				currentInvoc.setUUID(uuid);
				Requestor req = new Requestor(currentInvoc,this.socket,this.senderInfos);
				req.setResponseMap(responseMap);
				executor.execute(req);
			}
		}
		executor.shutdown();
		System.out.println("Requestor is stopped!");
	}
	
	private InstanceInfo performLookupInRegister(String targetID) {
		return null;
	}
	
	public synchronized void stop() {
		this.isClosed = true;
	}
	
	private synchronized boolean isClosed() {
		return this.isClosed;
	}
}
