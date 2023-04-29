package CF;

import java.io.IOException;

public class RecieverBroker <T> {
	private int port;
	private String ipAdress;
	private RecieverController controller;
	private T remoteObject; 
	private Thread server;
	
	public RecieverBroker(int port, String ipAdress,T object) {
	
	}
	public void registerRemoteObject(T remoteObject) {
		
	}
	
	public void startListening() {
	}
	public void stopListening() {
		
	}
	
}
