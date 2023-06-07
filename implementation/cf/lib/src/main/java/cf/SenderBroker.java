package cf;

import java.util.HashMap;

public class SenderBroker {
	private HashMap<String,InstanceInfo> register = null;
	private String instanceID = null;
	private int portNumber;
	private String ipAdress = null;
	private RequestorCoordinator requestor = null;
	private InstanceType msType;
	
	
	private MSForeCastProxy foreCastProxy = null;
	private MSExchangeProxy exchangeProxy = null;
	private MSProsumerProxy prosumerProxy = null;
	private MSStorageProxy  storageProxy = null;
	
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
	
	public MSForeCastProxy createForeCastProxy() {
		if(foreCastProxy == null) {
			return new MSForeCastProxy(this.requestor);
		}
		return this.foreCastProxy;
	}
	
	public MSExchangeProxy createExchangeProxy() {
		if(this.exchangeProxy == null)
			return new MSExchangeProxy(this.requestor);
		return this.exchangeProxy;
	}
	
	public MSStorageProxy createMSStorageProy() {
		if(this.storageProxy == null) {
			return new MSStorageProxy(this.requestor);
		}
		return this.storageProxy;
	}
	
	public MSProsumerProxy createProsumerProxy() {
		if(this.prosumerProxy == null)
			return new MSProsumerProxy(this.requestor);
		return this.prosumerProxy;
	}
	
	
	
}
