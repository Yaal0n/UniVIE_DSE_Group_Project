package cf;

import java.util.HashMap;

public class SenderBroker {
	private HashMap<String,InstanceInfo> register = null;
	private String instanceID = null;
	private int portNumber;
	private String ipAdress = null;
	private RequestorCoordinator requestor = null;
	private InstanceType msType;
	private Object lockForSubmitInvoc = new Object();
	private Object lockForCheckingInstances = new Object();
	
	public SenderBroker(HashMap<String,InstanceInfo> register, String instanceID, int port, String ip,InstanceType type  ) {
		this.register = register;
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
		synchronized(lockForSubmitInvoc) {
			InvocationData invoc = new InvocationData(request,callback);
			this.requestor.submitTask(invoc);
		}
	}

	public boolean checkIfInstanceTypeIsOnline(InstanceType msexchange) {
		synchronized(lockForCheckingInstances) {
			return this.requestor.checkForInstanceType(msexchange);
		}
	}
	
	public boolean checkIfSpecificInstanceIsOnline(String instanceID) {
		synchronized(lockForCheckingInstances) {
			return this.requestor.checkIfSpecificInstanceIsOnline(instanceID);
		}
	}
	
}
