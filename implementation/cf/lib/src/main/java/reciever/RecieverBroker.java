package reciever;

import messageEnums.InstanceType;
import models.IProcessRequest;
import models.InstanceInfo;

public class RecieverBroker {
	private int port;
	private String ipAdress;
	private RecieverController controller;
	private IProcessRequest<?> remoteObject; 
	private Thread server;
	private InstanceType msType;
	private String instanceID;
	public RecieverBroker(int port, String ipAdress,InstanceType msType,String id) {
		this.port = port;
		this.ipAdress = ipAdress;
		this.msType = msType;
		this.instanceID = id;
		
	}
	
	public void registerRemoteObject(IProcessRequest<?> remoteObject) {
		this.remoteObject = remoteObject;
	}
	
	public void startListening() {
		System.out.println("Starts Listening!");		
		controller = new RecieverController (new InstanceInfo(this.msType,this.port,this.ipAdress,this.instanceID),remoteObject);
		server = new Thread(controller);
		server.start(); 
	}
	
	public void stopListening() {
		controller.stop();
	}
	
}
