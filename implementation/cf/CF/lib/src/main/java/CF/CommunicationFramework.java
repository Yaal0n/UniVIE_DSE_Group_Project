package CF;

import java.util.HashMap;

public class CommunicationFramework {
	private static CommunicationFramework instance = null;
	private HashMap<String,InstanceInfo> register = NetworkScanner.scanNetworkForInstances();
	
	public SenderBroker createSenderBroker(String instanceID,int port, String ip) {
		return null;
		
	}
	public RecieverBroker createRecieverBroker(int port,String ipAdress,RemoteObject remoteObject) {
		return null;
	}
	public static CommunicationFramework getInstance() {
		if(instance == null) {
			instance = new CommunicationFramework();
		}
		return instance;
	}
	
	private void startScanning() {
		
	}
	
}
