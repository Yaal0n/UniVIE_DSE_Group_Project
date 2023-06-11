package cf;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Queue;

public class RecieverRequestHandler <T>implements Runnable {
	private Invoker invoker;
	private DatagramPacket currentPacket;
	private DatagramSocket socket;
	private IProcessRequest<?,?,?,?> remoteObject;
	private InstanceInfo hostInfos;
	public RecieverRequestHandler(DatagramPacket packet, IProcessRequest<?,?,?,?> remoteObject, DatagramSocket socket,InstanceInfo hostInfos) {
		this.currentPacket = packet;
		this.remoteObject = remoteObject;
		this.socket = socket;
		this.hostInfos = hostInfos;
		this.invoker = new Invoker(remoteObject,this.hostInfos);
	}
	
	@Override
	public void run() {
		DatagramPacket response = invoker.invoke(this.currentPacket.getData());
		
		try {
			socket.send(response);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	
}
