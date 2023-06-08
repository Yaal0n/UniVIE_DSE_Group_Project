package cf;

import java.io.IOException;

public class RecieverBroker <T> {
	private int port;
	private String ipAdress;
	private RecieverController<T> controller;
	private IProcessRequest<?,?,?,?> remoteObject; 
	private Thread server;
	private InstanceType msType;
	public RecieverBroker(int port, String ipAdress,InstanceType msType) {
		this.port = port;
		this.ipAdress = ipAdress;
		this.msType = msType;
	}
	
	public void registerRemoteObject(IProcessRequest<?,?,?,?> remoteObject) {
		this.remoteObject = remoteObject;
	}
	
	public void startListening() {
		System.out.println("Starts Listening!");		
		controller = new RecieverController<T>(new InstanceInfo(this.msType,this.port,this.ipAdress),remoteObject);
		server = new Thread(controller);
		server.start();
	}
	
	public void stopListening() {
		controller.stop();
	}
	
}
