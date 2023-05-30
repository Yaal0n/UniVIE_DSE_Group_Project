package cf;

import java.util.HashMap;

public class SenderBroker {
	private HashMap<String,InstanceInfo> register = null;
	private String hostID = null;
	private int portNumber;
	private String ipAdress = null;
	private RequestorCoordinator requestor = null;
	
	private MSForeCastProxy foreCastProxy = null;
	
	public SenderBroker(HashMap<String,InstanceInfo> register, String hostID, int port, String ip  ) {
		this.register = register;
		this.hostID = hostID;
		this.portNumber = port;
		this.ipAdress = ip;
	}
	
	public void startRequestor() {
		this.requestor = new RequestorCoordinator(new HashMap<String,InstanceInfo>(),this.portNumber,this.ipAdress);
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
}
