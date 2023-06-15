package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RecieverController <T> implements Runnable {
	private DatagramSocket socket;
	
	private ExecutorService executor = Executors.newFixedThreadPool(10); 
	
	private boolean isClosed = false;
	private InstanceInfo hostInfos;
	
	
	private Invoker invoker;
	private RecieverRequestHandler<T> handler;
	private IProcessRequest<?,?,?,?> remoteObject;
	
	private Map<String,ResponseMessage> allUUIDSFromRequestThatGotAlreadyServed = Collections.synchronizedMap(new HashMap<>());
	private Object writeLock = new Object();
	
	public RecieverController(InstanceInfo hostInfos,IProcessRequest<?,?,?,?> remoteObject) {
		this.remoteObject = remoteObject;
		this.hostInfos = hostInfos;
	}
	
	@Override
	public void run() {
		try {
			socket = new DatagramSocket(hostInfos.getPort(),InetAddress.getByName(hostInfos.getIp()));
			while(!this.isClosed()) {
				byte[] buffer = new byte[5000];
				DatagramPacket packet = new DatagramPacket(buffer,buffer.length);

				// System.out.println("Server is waiting...");
				socket.receive(packet);
				// System.out.println("Server has recieved Packet...");
				
				RecieverRequestHandler<T> handler = new RecieverRequestHandler<T>(packet,remoteObject,socket,this.hostInfos,allUUIDSFromRequestThatGotAlreadyServed);
				handler.setLockObject(this.writeLock);
				executor.execute(handler);
			}
			executor.shutdown();
		}catch(IOException e) {
			if(isClosed) {
				System.out.println("Server is closed...");
				executor.shutdown();
			}
			e.getStackTrace();
		}
	}
	
	public synchronized void stop() {
		this.isClosed = true;
		this.socket.close();
	}
	
	private synchronized boolean isClosed() {
		return this.isClosed;
	} 
}
