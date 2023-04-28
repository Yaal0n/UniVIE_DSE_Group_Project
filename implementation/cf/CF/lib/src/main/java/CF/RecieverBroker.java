package CF;

import java.io.IOException;

public class RecieverBroker <T> {
	private int port;
	private String ipAdress;
	private RecieverController controller;
	private T remoteObject; 
	private Thread server;
	
	public RecieverBroker(int port, String ipAdress,RemoteObject object) {
	
	}
	public void registerRemoteObject(T remoteObject) {
		this.remoteObject = remoteObject;
	}
	
	public void startServer() {
	}
	public void closeServer() {
		
	}
	
}
