package sender;


import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ConcurrentLinkedQueue;

import java.util.concurrent.ConcurrentHashMap;

import cf.UUIDGenerator;
import messageEnums.ErrorCode;
import messages.RequestMessage;
import messages.ResponseMessage;
import models.InstanceInfo;
import models.InstanceType;
import models.InvocationData;

public class RequestorCoordinator implements Runnable{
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
	
	private Map<String, ResponseMessage<?>> responseMap = Collections.synchronizedMap(new HashMap<>());
	
	private Map<String,InstanceInfo> serviceRegister = Collections.synchronizedMap(new HashMap<>());
	
	
	
	private InstanceInfo senderInfos;
	
	
	public RequestorCoordinator(HashMap<String, InstanceInfo> register,int port, String ip,InstanceType type,String id) {
        this.portNumber = port;
        this.msType = type;
        this.ipAdress = ip;
        this.isClosed = false;
        this.toDo = new ConcurrentLinkedQueue<>();
        this.instanceID = id;

        try {
            this.socket = new DatagramSocket(port,InetAddress.getByName(ip));
        } catch (SocketException | UnknownHostException e) {
            e.printStackTrace();
        }


        this.senderInfos = new InstanceInfo(this.msType,this.portNumber,this.ipAdress,this.instanceID);

        this.keeper = new ResponseKeeper(responseMap,this.socket,this.serviceRegister);

        this.netScanner = new NetworkScanner(this.socket,this.serviceRegister,this.senderInfos);

    }
	
	public synchronized void submitTask(InvocationData invoc) {
		toDo.add(invoc);
	}
	
	
	@Override
	public void run() {
		new Thread(this.keeper).start();
		new Thread(this.netScanner).start();

		
		while(!isClosed()) {
			if(!this.toDo.isEmpty()) {

				InvocationData newInvoc = toDo.poll();
				
				LinkedList<InstanceInfo> destinationInstances = getAllInstancesforBroadCasting(newInvoc.getRequest());

				if(destinationInstances.isEmpty()) {
					this.informClientAboutError(newInvoc);
				}
				else {
					Requestor req = new Requestor(newInvoc,this.socket,this.senderInfos,destinationInstances);
					req.setResponseMap(responseMap);
					executor.execute(req);
				}
			}
		}
		executor.shutdown();
		this.netScanner.close();
		this.keeper.close();
		this.socket.close();
		System.out.println("Requestor is stopped!");
	}


	private void informClientAboutError(InvocationData newInvoc) {
		ResponseMessage<String> errorMessage = new ResponseMessage<String>(this.senderInfos, null);
		errorMessage.setCorrelationID(UUIDGenerator.generateUUID());
		errorMessage.setErrorCode(ErrorCode.NO_INSTANCES_FOUND);
		Callback callback = newInvoc.getCallback();
		HashMap<String,ResponseMessage<?>> responseMap = new HashMap<String,ResponseMessage<?>>();
		responseMap.put(errorMessage.getCorrelationID(), errorMessage);
		callback.setResponses(responseMap);
		
	}

	
	private LinkedList<InstanceInfo> getAllInstancesforBroadCasting(RequestMessage request) {
		HashMap<String,InstanceInfo> targetInstanzesMap = new HashMap<>();
		LinkedList<InstanceInfo> targetInstanzesList = new LinkedList<>();

		long startTime = System.currentTimeMillis();

		do {
			ConcurrentHashMap<String, InstanceInfo> copyOfServiceRegister = new ConcurrentHashMap<>(serviceRegister);

			for (Map.Entry<String, InstanceInfo> entry : copyOfServiceRegister.entrySet()) {
			    String key = entry.getKey();
			    InstanceInfo value = entry.getValue();
			    if (value.getType() == request.getTargetInstanceType()){
			        targetInstanzesMap.put(key, value);
			    }
			}
//			Iterator<Map.Entry<String, InstanceInfo>> iterator = this.serviceRegister.entrySet().iterator();
//			while (iterator.hasNext()) {
//			    Map.Entry<String, InstanceInfo> entry = iterator.next();
//			    String key = entry.getKey();
//			    InstanceInfo value = entry.getValue();
//			    if (value.getType() == request.getTargetInstanceType()){
//			        targetInstanzesMap.put(key, value);
//			    }
//			}
		} while (System.currentTimeMillis() - startTime < 0.500);
		
		targetInstanzesList = new LinkedList<InstanceInfo>(targetInstanzesMap.values());
		return targetInstanzesList;
	}

	public boolean checkForInstanceType(InstanceType type) {
		for(InstanceInfo info : this.serviceRegister.values()) {
			if(info.getType() == type)
				return true;
		}
		return false;
	}

	public boolean checkIfInstanceWithIDisOnline(String instanceID) {
		return this.serviceRegister.containsKey(instanceID);
	}
	

	public synchronized void stop() {
		this.isClosed = true;
	}
	
	private synchronized boolean isClosed() {
		return this.isClosed;
	}
	
}
