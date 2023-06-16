package cf;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class RecieverRequestHandler <T>implements Runnable {
	private Invoker invoker;
	private DatagramPacket currentPacket;
	private DatagramSocket socket;
	private IProcessRequest<?,?,?,?> remoteObject;
	private InstanceInfo hostInfos;
	private Object lock;
	
	public RecieverRequestHandler(DatagramPacket packet, IProcessRequest<?,?,?,?> remoteObject, DatagramSocket socket,InstanceInfo hostInfos,Map<String,ResponseMessage> allUUIDS) {
		this.currentPacket = packet;
		this.remoteObject = remoteObject;
		this.socket = socket;
		this.hostInfos = hostInfos;
		this.lock = lock;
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
