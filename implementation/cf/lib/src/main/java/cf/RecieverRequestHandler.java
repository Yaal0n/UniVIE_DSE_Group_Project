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
	private int targetPort;
	private String targetIP;
	private T remoteObject;
	
	public RecieverRequestHandler(DatagramPacket packet,T remoteObject) {
		
	}
	
	@Override
	public void run() {
	}
	
	private void setTargetInfo(DatagramPacket packet){
	}
}
