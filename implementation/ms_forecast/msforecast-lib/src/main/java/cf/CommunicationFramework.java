package cf;

import java.util.HashMap;

public class CommunicationFramework  <T>{
	private static CommunicationFramework instance = null;
	private HashMap<String,InstanceInfo> register = null;
	private NetworkScanner scanner = null;
	
	private CommunicationFramework() {
		
	}
	
	
	public RecieverBroker createRecieverBroker(int port,String ipAdress,String instanceID,InstanceType msType) {
		return new RecieverBroker(port,ipAdress,msType,instanceID);
	}
	
	
	public SenderBroker createSenderBroker(int port, String ip,String instanceID,InstanceType msType) {
		return new SenderBroker(register,instanceID,port,ip,msType);
		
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
