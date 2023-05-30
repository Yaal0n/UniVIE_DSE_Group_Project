package cf;

import java.io.IOException;

public class RecieverBroker <T> {
	private int port;
	private String ipAdress;
	private RecieverController<T> controller;
	private IProcessRequest<?,?,?,?> remoteObject; 
	private Thread server;
	
	public RecieverBroker(int port, String ipAdress) {
		this.port = port;
		this.ipAdress = ipAdress;
	}
	
	public void registerRemoteObject(IProcessRequest<?,?,?,?> remoteObject) {
		this.remoteObject = remoteObject;
	}
	
	public void startListening() {
		System.out.println("Starts Listening!");
		controller = new RecieverController<T>(port, ipAdress, remoteObject);
		server = new Thread(controller);
		server.start();
	}
	
	public void stopListening() {
		controller.stop();
	}
	
}
