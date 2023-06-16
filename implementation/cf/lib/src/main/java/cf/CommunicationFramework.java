package cf;

import java.util.HashMap;

import messageEnums.InstanceType;
import models.InstanceInfo;
import reciever.RecieverBroker;
import sender.SenderBroker;

public class CommunicationFramework {
	private static CommunicationFramework instance = null;
	private HashMap<String,InstanceInfo> register = null;
	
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
	
}
