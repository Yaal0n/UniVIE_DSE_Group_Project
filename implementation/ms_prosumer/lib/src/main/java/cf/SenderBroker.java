package cf;

import java.util.HashMap;

public class SenderBroker {
	private HashMap<String,InstanceInfo> register = null;
	private String hostID = null;
	private int portNumber;
	private String ipAdress = null;
	private RequestorCoordinator requestor = null;
	private InstanceType msType;
	
	
	private MSForeCastProxy foreCastProxy = null;
	private MSExchangeProxy exchangeProxy = null;
	
	
	public SenderBroker(HashMap<String,InstanceInfo> register, String hostID, int port, String ip,InstanceType type  ) {
		this.register = register;
		this.hostID = hostID;
		this.portNumber = port;
		this.ipAdress = ip;
		this.msType = type;
	}
	
	public void startRequestor() {
		this.requestor = new RequestorCoordinator(new HashMap<String,InstanceInfo>(),this.portNumber,this.ipAdress,this.msType);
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
}
