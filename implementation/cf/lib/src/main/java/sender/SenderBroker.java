package sender;

import java.util.HashMap;

import messageEnums.InstanceType;
import messages.RequestMessage;
import models.Callback;
import models.InstanceInfo;
import models.InvocationData;

public class SenderBroker {
	private String instanceID = null;
	private int portNumber;
	private String ipAdress = null;
	private RequestorCoordinator requestor = null;
	private InstanceType msType;
	
	
	public SenderBroker(HashMap<String,InstanceInfo> register, String instanceID, int port, String ip,InstanceType type  ) {
		this.instanceID = instanceID;
		this.portNumber = port;
		this.ipAdress = ip;
		this.msType = type;
	}
	
	public void startRequestor() {
		this.requestor = new RequestorCoordinator(new HashMap<String,InstanceInfo>(),this.portNumber,this.ipAdress,this.msType,this.instanceID);
		Thread requestorThread = new Thread(this.requestor);
		requestorThread.start();
	}
	 
	public void stop() {
		this.requestor.stop();
	}
	
	public void send(RequestMessage request, Callback callback) {
		InvocationData invoc = new InvocationData(request,callback);
		this.requestor.submitTask(invoc);
	}

	public boolean checkIfInstanceTypeIsOnline(InstanceType type) {
		return this.requestor.checkForInstanceType(type);
	}
	
	public boolean checkIfInstanceWithIDisOnline(String instanceID) {
		return this.requestor.checkIfInstanceWithIDisOnline(instanceID);
	}
	
}
