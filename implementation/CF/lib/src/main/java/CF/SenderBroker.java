package CF;

import java.util.HashMap;

public class SenderBroker {
	private HashMap<String,InstanceInfo> register = null;
	private String hostID = null;
	private int portNumber;
	private String ipAdress = null;
	private RequestorCoordinator requestor = null;
	
	public SenderBroker(HashMap<String,InstanceInfo> register, String hostID, int port, String ip  ) {
		
	}
	
	public RequestorCoordinator createRequestor() {
		return null;
	}
}
