package reciever;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.Map;

import messages.ResponseMessage;
import models.IProcessRequest;
import models.InstanceInfo;

public class RecieverRequestHandler implements Runnable {
	private Invoker invoker;
	private DatagramPacket currentPacket;
	private DatagramSocket socket;
	private InstanceInfo hostInfos;
	private Object lock;
	
	public RecieverRequestHandler(DatagramPacket packet, IProcessRequest<?> remoteObject, DatagramSocket socket,InstanceInfo hostInfos,Map<String,ResponseMessage<?>> allUUIDS) {
		this.currentPacket = packet;
		this.socket = socket;
		this.hostInfos = hostInfos;
		this.invoker = new Invoker(remoteObject,this.hostInfos,allUUIDS);
	}
	
	@Override
	public void run() {
		
		DatagramPacket response = invoker.invoke(this.currentPacket.getData(),lock);
		try {
			socket.send(response);
		} catch (IOException e) {
			e.printStackTrace();
		}
	
	}
	
	public void setLockObject(Object lock) {
		this.lock = lock;
	}
	
}
