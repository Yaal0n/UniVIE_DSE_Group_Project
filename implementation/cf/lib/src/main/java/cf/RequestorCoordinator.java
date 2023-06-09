package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RequestorCoordinator implements Runnable{
	private String senderId = null;
	private ExecutorService executor = Executors.newFixedThreadPool(10); 
	private NetworkScanner netScanner;
	private InstanceType msType;
	private String instanceID;
	
	private int portNumber;
	private String ipAdress;
	private DatagramSocket socket;
	
	private boolean isClosed;
	
	private Queue<InvocationData> toDo;
	
	private ResponseKeeper keeper;
	
	private Map<String, ResponseMessage> responseMap = Collections.synchronizedMap(new HashMap<>());
	
	private Map<String,InstanceInfo> serviceRegister = Collections.synchronizedMap(new HashMap<>());
	
	
	
	private InstanceInfo senderInfos;
	
	
	public RequestorCoordinator(HashMap<String, InstanceInfo> register,int port, String ip,InstanceType type,String id) {
		this.portNumber = port;
		this.msType = type;
		this.ipAdress = ip;
		this.isClosed = false;
		this.toDo = new LinkedList<InvocationData>();
		this.instanceID = id;
		
		try {
			this.socket = new DatagramSocket(port,InetAddress.getByName(ip));
		} catch (SocketException | UnknownHostException e) {
			e.printStackTrace();
		}
		
		//das muss weg
		this.senderInfos = new InstanceInfo(this.msType,this.portNumber,this.ipAdress,this.instanceID);
		
		this.keeper = new ResponseKeeper(responseMap,this.socket,this.serviceRegister); //maybe own socket idk
		
		this.netScanner = new NetworkScanner(this.socket,this.serviceRegister,this.senderInfos);
		
	}
	
	public synchronized void submitTask(InvocationData invocation) {
		toDo.add(invocation);
	}
	
	
	@Override
	public void run() {
		new Thread(this.keeper).start();
		new Thread(this.netScanner).start();
		
		while(!isClosed()) {
			if(!this.toDo.isEmpty()) {
				InvocationData currentInvoc = toDo.poll();
				String uuid = UUIDGenerator.generateUUID();
				currentInvoc.setUUID(uuid);
				
				if(currentInvoc.isBroadcasting()) {
					LinkedList<InstanceInfo> instances = getAllInstancesforBroadCasting(currentInvoc);
					if(instances.isEmpty()) {
						Callback<?> callback = currentInvoc.getCallbackObject();
						callback.setErrorCode(ErrorCode.NO_INSTANCES_FOUND);
						callback.onError();
					}
					else {
						for(InstanceInfo recieverInfo : instances) {
							Requestor req = new Requestor(currentInvoc,this.socket,this.senderInfos,this.serviceRegister,recieverInfo);
							req.setResponseMap(responseMap);
							executor.execute(req);
						}
					}
				}
				
				else {
					Requestor req = new Requestor(currentInvoc,this.socket,this.senderInfos,this.serviceRegister);
					req.setResponseMap(responseMap);
					executor.execute(req);
				}
				System.out.println("Reqeustor war hier");
			}
		}
		executor.shutdown();
		this.netScanner.close();
		this.keeper.close();
		this.socket.close();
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
	
	private LinkedList<InstanceInfo> getAllInstancesforBroadCasting(InvocationData invocData) {
		HashMap<String,InstanceInfo> targetInstanzesMap = new HashMap<>();
		LinkedList<InstanceInfo> targetInstanzesList = new LinkedList<>();

		long startTime = System.currentTimeMillis();

		do {
		    for (Map.Entry<String, InstanceInfo> entry : this.serviceRegister.entrySet()) {
		        String key = entry.getKey();
		        InstanceInfo value = entry.getValue();
		        if (value.getType() == invocData.getServiceType()) {
		        	targetInstanzesMap.put(key,value);
		        }
		    }
		} while (System.currentTimeMillis() - startTime < 2000);
		
		targetInstanzesList = new LinkedList<InstanceInfo>(targetInstanzesMap.values());
		return targetInstanzesList;
	}
	
}
