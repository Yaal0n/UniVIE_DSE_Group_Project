package CF;

import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RequestorCoordinator{
	private HashMap<String, InstanceInfo> register = null;
	private String senderId = null;
	private ExecutorService executor = Executors.newFixedThreadPool(10); 
	
	
	
	//Worker
	public RequestorCoordinator(HashMap<String, InstanceInfo> register,String senderID,int port, String ip) {
		
	}
	
	
	public PollObject sendAsynch(String targetInstanceID,MethodName methodName,ParameterObject params) throws ClassNotFoundException {
		return null;
	}
	
	private InstanceInfo performLookupInRegister(String targetID) {
		return null;
	}
}
