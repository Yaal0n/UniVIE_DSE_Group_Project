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
	
	public RecieverRequestHandler(DatagramPacket packet, IProcessRequest<?,?,?,?> remoteObject, DatagramSocket socket) {
		this.currentPacket = packet;
		this.remoteObject = remoteObject;
		this.socket = socket;
		this.invoker = new Invoker(remoteObject);
	}
	
	@Override
	public void run() {
		byte[] data = invoker.invoke(this.currentPacket.getData());
		
		InetAddress ip = currentPacket.getAddress();
		int port = currentPacket.getPort();
		
		DatagramPacket response = new DatagramPacket(data,data.length,ip,port);
		
		try {
			socket.send(response);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	
}
