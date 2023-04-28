package CF;

import java.util.HashMap;

public class SenderBroker {
	private HashMap<String,InstanceInfo> register = null;
	private RequestorCoordinator requestor = null;
	private String hostID = null;

	
	public SenderBroker(HashMap<String,InstanceInfo> register, String instanceID,int port , String ip) {
	
	}
	
	public RequestorCoordinator createRequestor() {
		return null;
	}
}
