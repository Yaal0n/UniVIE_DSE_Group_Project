package CF;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Queue;

public class RecieverRequestHandler implements Runnable {
	private Invoker invoker;
	private DatagramPacket currentPacket;
	private Queue <byte[]> toDo;
	private int targetPort;
	private String targetIP;
	private RemoteObject object;
	
	public RecieverRequestHandler(DatagramPacket packet,RemoteObject remoteObject) {
		
	}
	
	@Override
	public void run() {
	}
	
	private void setTargetInfo(DatagramPacket packet) throws ClassNotFoundException, IOException {
	}
}
