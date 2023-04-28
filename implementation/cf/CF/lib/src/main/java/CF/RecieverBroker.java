package CF;

import java.io.IOException;

public class RecieverBroker {
	private int port;
	private String ipAdress;
	private RecieverController controller;
	private RemoteObject remoteObject; 
	private Thread server;
	
	public RecieverBroker(int port, String ipAdress,RemoteObject object) {
	
	}
	
	public void startServer() {
	}
	public void closeServer() {
		
	}
	
}
