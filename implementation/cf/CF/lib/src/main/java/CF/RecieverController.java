package CF;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RecieverController <T> implements Runnable {
	private int port;
	private String ipAdress;
	private Queue<byte[]> toTo; //vielleicht nicht brauchen
	private Queue<byte[]> outgoing;
	private ExecutorService executor = Executors.newFixedThreadPool(10); 
	private T remoteObject;
	
	public RecieverController(int port, String ipAdress,T remoteObject) {
		
	}
	
	@Override
	public void run() {
	
	}
	
}
